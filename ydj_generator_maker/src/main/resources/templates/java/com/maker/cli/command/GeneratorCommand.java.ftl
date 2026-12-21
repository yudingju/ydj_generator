package ${basePackage}.cli.command;

import cn.hutool.core.bean.BeanUtil;
import ${basePackage}.generator.file.FileGenerator;
import ${basePackage}.model.DataModel;
import freemarker.template.TemplateException;
import lombok.Data;
import picocli.CommandLine;

import java.io.IOException;

@CommandLine.Command(name = "generator", description = "生成代码", mixinStandardHelpOptions = true)
@Data
public class GeneratorCommand implements Runnable {

<#list modelConfig.models as modelInfo>
    <#-- 有分组 -->
    <#if modelInfo.groupKey??>
    /**
     * ${modelInfo.groupName}
     */
    public ${modelInfo.type} ${modelInfo.groupKey} = new ${modelInfo.type}();


    <#if modelInfo.description??>
    /**
     * ${modelInfo.description}
     */
    </#if>
    @CommandLine.Option(names = {"-${modelInfo.abbr}", "--${modelInfo.fileName}"}, arity = "0..1", description = "${modelInfo.description}", interactive = true, echo = true)
    private ${modelInfo.type} ${modelInfo.fileName} <#if modelInfo.defaultValue??> = ${modelInfo.defaultValue?c}</#if>;
</#list>


    @Override
    public void run() {
        DataModel dataModel = new DataModel();
        BeanUtil.copyProperties(this, dataModel);
        System.out.println("配置信息：" + dataModel);
        try {
            FileGenerator.doGenerate(dataModel);
        } catch (IOException | TemplateException e) {
            throw new RuntimeException(e);
        }

    }
}
