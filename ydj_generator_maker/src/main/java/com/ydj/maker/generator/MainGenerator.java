package com.ydj.maker.generator;

import cn.hutool.core.io.FileUtil;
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
        // 输出路径
        outputBasePath = rootPath + File.separator + outputBasePath;

        if (!FileUtil.exist(outputBasePath)) {
            FileUtil.mkdir(outputBasePath);
        }

        // 将原始项目模板路径复制到目标路径的.source目录下
        String sourceRootPath = meta.getFileConfig().getSourceRootPath();
        String sourceOutputPath = outputBasePath + File.separator + ".source";
        StaticFileGenerator.copyByHutool(sourceRootPath, sourceOutputPath);

        // 读取 resources 目录
        ClassPathResource classPathResource = new ClassPathResource("");
        String inputResourcePath = classPathResource.getAbsolutePath();

        // Java包的路径
        // com.ydjStudy
        String basePackage = meta.getBasePackage();
        String outputBasePackagePath = StrUtil.join("/", StrUtil.split(basePackage, "."));
        // generated/src/main/java/com/ydjStudy
        String outputBasePackageJavaPath = outputBasePath + File.separator + "src/main/java/" + outputBasePackagePath;

        String inputFilePath;
        String outputFilePath;
        // model.DataModel
        inputFilePath = inputResourcePath + File.separator + "templates/java/com/maker/model/DataModel.java.ftl";
        outputFilePath = outputBasePackageJavaPath + File.separator + "model/DataModel.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // cli.command.ConfigCommand
        inputFilePath = inputResourcePath + File.separator + "templates/java/com/maker/cli/command/ConfigCommand.java.ftl";
        outputFilePath = outputBasePackageJavaPath + File.separator + "cli/command/ConfigCommand.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // cli.command.GeneratorCommand
        inputFilePath = inputResourcePath + File.separator + "templates/java/com/maker/cli/command/GeneratorCommand.java.ftl";
        outputFilePath = outputBasePackageJavaPath + File.separator + "cli/command/GeneratorCommand.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // cli.command.ListCommand
        inputFilePath = inputResourcePath + File.separator + "templates/java/com/maker/cli/command/ListCommand.java.ftl";
        outputFilePath = outputBasePackageJavaPath + File.separator + "cli/command/ListCommand.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // cli.CommandExecutor
        inputFilePath = inputResourcePath + File.separator + "templates/java/com/maker/cli/CommandExecutor.java.ftl";
        outputFilePath = outputBasePackageJavaPath + File.separator + "cli/CommandExecutor.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // generator.file.DynamicFileGenerator
        inputFilePath = inputResourcePath + File.separator + "templates/java/com/maker/generator/file/DynamicFileGenerator.java.ftl";
        outputFilePath = outputBasePackageJavaPath + File.separator + "generator/file/DynamicFileGenerator.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // generator.file.FileGenerator
        inputFilePath = inputResourcePath + File.separator + "templates/java/com/maker/generator/file/FileGenerator.java.ftl";
        outputFilePath = outputBasePackageJavaPath + File.separator + "generator/file/FileGenerator.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // generator.file.StaticFileGenerator
        inputFilePath = inputResourcePath + File.separator + "templates/java/com/maker/generator/file/StaticFileGenerator.java.ftl";
        outputFilePath = outputBasePackageJavaPath + File.separator + "generator/file/StaticFileGenerator.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // Main
        inputFilePath = inputResourcePath + File.separator + "templates/java/com/maker/Main.java.ftl";
        outputFilePath = outputBasePackageJavaPath + File.separator + "Main.java";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // pom.xml
        inputFilePath = inputResourcePath + File.separator + "templates/pom.xml.ftl";
        outputFilePath = outputBasePath + File.separator + "pom.xml";
        DynamicFileGenerator.doGenerator(inputFilePath, outputFilePath, meta);

        // README.md
        inputFilePath = inputResourcePath + File.separator + "templates/README.md.ftl";
        outputFilePath = outputBasePath + File.separator + "README.md";
        StaticFileGenerator.copyByHutool(inputFilePath, outputFilePath);

        // 构建jar包
        JarGenerator.doGenerator(outputBasePath);

        // 封装脚本
        String shellOutputFilePath = outputBasePath + File.separator + "generator";
        String jarName = String.format("%s-%s-SNAPSHOT-jar-with-dependencies.jar", meta.getName(), meta.getVersion());
        String jarPath = "target/" + jarName;
        ScriptGenerator.doGenerator(shellOutputFilePath, jarPath);

        // 制作精装版 代码生成器
        String distOutputRootPath = outputBasePath + "-dist";
        // .source生成代码模板路径
        FileUtil.copy(sourceOutputPath, distOutputRootPath, true);

        // target文件路径生成
        String distTargetRootPath = distOutputRootPath + File.separator + "target";
        if(!FileUtil.exist(distTargetRootPath)){
            FileUtil.mkdir(distTargetRootPath);
        }

        // .jar生成jar包路径
        String distJarRootPath = distOutputRootPath + File.separator + jarPath;
        String oriJarPath = outputBasePath + File.separator + jarPath;
        FileUtil.copy(oriJarPath, distJarRootPath, true);

        // .shell封装脚本路径
        String distShellRootPath = distOutputRootPath + File.separator + "generator.sh";
        String oriShellRootPath = shellOutputFilePath + ".sh";
        FileUtil.copy(oriShellRootPath, distShellRootPath, true);

        // .bat封装脚本路径
        String distBatRootPath = distOutputRootPath + File.separator + "generator.bat";
        String oriBatRootPath = shellOutputFilePath + ".bat";
        FileUtil.copy(oriBatRootPath, distBatRootPath, true);

    }
}
