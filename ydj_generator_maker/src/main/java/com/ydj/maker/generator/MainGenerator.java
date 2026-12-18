package com.ydj.maker.generator;

import cn.hutool.core.io.resource.ClassPathResource;
import cn.hutool.core.util.StrUtil;
import com.ydj.maker.generator.file.DynamicFileGenerator;
import com.ydj.maker.generator.file.StaticFileGenerator;
import com.ydj.maker.meta.Meta;
import com.ydj.maker.meta.MetaManager;

import java.io.File;

public class MainGenerator {


    public static void main(String[] args) {
        Meta meta = MetaManager.getMetaObject();
        System.out.println(meta);
        String rootPath = System.getProperty("user.dir"); // 项目根目录
        String inputRootPath = meta.getFileConfig().getInputRootPath();
        String outputBasePath = meta.getFileConfig().getOutputPath();
        String basePackage = meta.getBasePackage();
        outputBasePath = rootPath + File.separator + outputBasePath;
//        StaticFileGenerator.copyByHutool(inputRootPath, outputBasePath);

//        String resourcePath = inputRootPath + File.separator + "src/main/resources";
        // 读取 resources 目录
        ClassPathResource classPathResource = new ClassPathResource("");
        String resourcePath = classPathResource.getAbsolutePath();

        String javaPath = outputBasePath + File.separator + "src/main/java" + File.separator + StrUtil.join("/", StrUtil.split(basePackage, "."));

        // ConfigCommand.java
        String inputFilePath = resourcePath + "/templates/java/com/maker/cli/command/ConfigCommand.java.ftl";
        String outputFilePath = javaPath + File.separator + "cli/command/ConfigCommand.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // GeneratorCommand.java
        inputFilePath = resourcePath + "/templates/java/com/maker/cli/command/GeneratorCommand.java.ftl";
        outputFilePath = javaPath + File.separator + "cli/command/GeneratorCommand.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // ListCommand.java
        inputFilePath = resourcePath + "/templates/java/com/maker/cli/command/ListCommand.java.ftl";
        outputFilePath = javaPath + File.separator + "cli/command/ListCommand.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // CommandExecutor.java
        inputFilePath = resourcePath + "/templates/java/com/maker/cli/CommandExecutor.java.ftl";
        outputFilePath = javaPath + File.separator + "cli/CommandExecutor.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // DynamicFileGenerator.java
        inputFilePath = resourcePath + "/templates/java/com/maker/generator/file/DynamicFileGenerator.java.ftl";
        outputFilePath = javaPath + File.separator + "generator/file/DynamicFileGenerator.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // FileGenerator.java
        inputFilePath = resourcePath + "/templates/java/com/maker/generator/file/FileGenerator.java.ftl";
        outputFilePath = javaPath + File.separator + "generator/file/FileGenerator.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // StaticFileGenerator.java
        inputFilePath = resourcePath + "/templates/java/com/maker/generator/file/StaticFileGenerator.java.ftl";
        outputFilePath = javaPath + File.separator + "generator/file/StaticFileGenerator.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // DataModel.java
        inputFilePath = resourcePath + "/templates/java/com/maker/model/DataModel.java.ftl";
        outputFilePath = javaPath + File.separator + "model/DataModel.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // Main.java
        inputFilePath = resourcePath + "/templates/java/com/maker/Main.java.ftl";
        outputFilePath = javaPath + File.separator + "Main.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // pom.xml
        inputFilePath = resourcePath + "/templates/pom.xml.ftl";
        outputFilePath = outputBasePath + File.separator + "pom.xml";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // README.md
        inputFilePath = inputRootPath + "/README.md";
        outputFilePath = outputBasePath + "/README.md";
        StaticFileGenerator.copyByHutool(inputFilePath, outputFilePath);
    }
}
