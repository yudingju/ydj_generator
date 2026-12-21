package ${basePackage}.generator.file;

import freemarker.template.TemplateException;

import java.io.File;
import java.io.IOException;

/**
 * 核心生成器
 */
public class FileGenerator {

    /**
     * 生成
     *
     * @param model 数据模型
     * @throws TemplateException
     * @throws IOException
     */
    public static void doGenerate(Object model) throws TemplateException, IOException {
        String inputRootPath = "${fileConfig.inputRootPath}";
        String outputRootPath = "${fileConfig.outputPath}";

        String inputPath;
        String outputPath;
    <#list fileConfig.files as fileInfo>
        <#if fileInfo.groupkey??>
        <#if fileInfo.condition??>
        <#list fileInfo.files as fileInfo>
        if(#{fileInfo.condition}){
            inputPath = new File(inputRootPath, "${fileInfo.inputPath}").getAbsolutePath();
            outputPath = new File(outputRootPath, "${fileInfo.outputPath}").getAbsolutePath();
            <#if fileInfo.generateType == "static">
            StaticFileGenerator.copyByHutool(inputPath, outputPath);
            <#else>
            DynamicFileGenerator.doGenerator(inputPath, outputPath, model);
            </#if>
        }
        </#list>
        </#if>
        </#if>
        inputPath = new File(inputRootPath, "${fileInfo.inputPath}").getAbsolutePath();
        outputPath = new File(outputRootPath, "${fileInfo.outputPath}").getAbsolutePath();
        <#if fileInfo.generateType == "static">
        StaticFileGenerator.copyByHutool(inputPath, outputPath);
        <#else>
        DynamicFileGenerator.doGenerator(inputPath, outputPath, model);
        </#if>
    </#list>
    }

}

