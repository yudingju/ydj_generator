package com.ydj.generator;

import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateExceptionHandler;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.TimeZone;

public class DynamicGenerator {

    /**
     * This is the main method that serves as the entry point for the Java application.
     * It retrieves the current working directory and prints it to the console.
     *
     * @param args Command line arguments passed to the program (not used in this method)
     */
    public static void main(String[] args) {
        // Get the current working directory of the user
        String rootPath = System.getProperty("user.dir");
        // Print the root path to the console
        System.out.println("rootPath:" + rootPath);
        // Construct input path for the FreeMarker template file
        String inputPath = rootPath + File.separator + "src/main/resources/templates/MainTemplate.java.ftl";
        // Construct output path for the generated Java file
        String outputPath = rootPath + File.separator + "src/main/java/com/ydj/generator/MainTemplate.java";
        // Create and configure the template model
        MainTemplateConfig model = new MainTemplateConfig();
        model.setLoop(false);        // Disable loop in template
        model.setAuthor("test");         // Set author name
        model.setOutputText("输出结果："); // Set output text
        // Generate output file based on template and model
        doGenerator(inputPath, outputPath, model);

    }

/**
 * Generates output file based on a template file and model data using FreeMarker

     *
 * @param inputPath Path to the input template file (.ftl file)
 * @param outputPath Path to the output file to be generated
 * @param model Data model to be used for template processing
 */
    public static void doGenerator(String inputPath, String outputPath, Object model) {
        try {
            // Create File objects for input and output paths
            File inputFile = new File(inputPath);
            String inputFileName = inputFile.getName();
            File outputFile = new File(outputPath);
            String outputFileName = outputFile.getName();
            // new 出 Configuration 对象，参数为 FreeMarker 版本号
            Configuration configuration = new Configuration(Configuration.VERSION_2_3_32);
            // 指定模板文件所在的路径
            configuration.setDirectoryForTemplateLoading(inputFile.getParentFile());
            // 设置模板文件使用的字符集
            configuration.setDefaultEncoding("utf-8");
            configuration.setTemplateExceptionHandler(TemplateExceptionHandler.RETHROW_HANDLER);
            configuration.setLogTemplateExceptions(false);
            configuration.setWrapUncheckedExceptions(true);
            configuration.setFallbackOnNullLoopVariable(false);
            configuration.setSQLDateAndTimeTimeZone(TimeZone.getDefault());
            configuration.setNumberFormat("0.######");  // now it will print 1000000
            // 创建模板对象，加载指定模板
            Template template = configuration.getTemplate(inputFileName);

            Writer out = new FileWriter(outputFileName);

            template.process(model, out);

            // 生成文件后别忘了关闭哦
            out.close();


        } catch (IOException | TemplateException e) {
            throw new RuntimeException(e);
        }
    }
}
