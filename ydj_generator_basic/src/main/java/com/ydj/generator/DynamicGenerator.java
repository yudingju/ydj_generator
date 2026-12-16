package com.ydj.generator;

import com.ydj.generator.model.MainTemplateConfig;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateExceptionHandler;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.TimeZone;

/**
 * 动态代码生成器类
 * 用于根据模板文件生成指定的Java代码
 */
public class DynamicGenerator {

    /**
     * 程序入口方法
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // 获取当前工作目录路径
        String rootPath = System.getProperty("user.dir");
        System.out.println("rootPath:" + rootPath);
        // 构建模板文件输入路径
        String inputPath = rootPath + File.separator + "src/main/resources/templates/MainTemplate.java.ftl";
        // 构建输出文件路径
        String outputPath = rootPath + File.separator + "src/main/java/com/ydj/generator/MainTemplate.java";
        // 创建模板配置对象
        MainTemplateConfig model = new MainTemplateConfig();
        model.setLoop(false);        // Disable loop in template
        model.setAuthor("test");         // Set author name
        model.setOutputText("输出结果："); // Set output text
        doGenerator(inputPath, outputPath, model);

    }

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
