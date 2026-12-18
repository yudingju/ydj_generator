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
        // 输入路径
        String inputRootPath = new File("${fileConfig.inputRootPath}").getAbsolutePath();
        String outputBasePath = "${fileConfig.outputPath}";
        String inputPath;
        String outputPath
    <#list fileConfig.files as fileInfo>
        inputPath = "${fileInfo.inputPath}";
        outputPath = "${fileInfo.outputPath}";
        <#if fileInfo.generateType == "static">
        // 生成静态文件
        StaticFileGenerator.copyByHutool(inputPath, outputPath);
        <#elseif fileInfo.generateType == "dynamic">
         DynamicFileGenerator.doGenerator(inputRootPath + File.separator + inputPath, outputBasePath + File.separator + outputPath, model);
        </#if>
    </#list>
    }

}

