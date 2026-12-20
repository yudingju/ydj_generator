package com.ydj.maker.generator;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ClassPathResource;
import cn.hutool.core.util.StrUtil;
import com.ydj.maker.generator.file.DynamicFileGenerator;
import com.ydj.maker.generator.file.StaticFileGenerator;
import com.ydj.maker.meta.Meta;
import com.ydj.maker.meta.MetaManager;
import freemarker.template.TemplateException;

import java.io.File;
import java.io.IOException;

public abstract class MainTemplateGenerator {

    /**
     * 执行代码生成方法
     * 该方法负责获取元数据对象并生成代码输出
     *
     * @throws TemplateException 当模板处理出现异常时抛出
     * @throws IOException       当文件操作出现异常时抛出
     */
    public void doGenerator() throws TemplateException, IOException {
        // 从元数据管理器获取元数据对象
        Meta meta = MetaManager.getMetaObject();
        // 生成输出路径
        String outputBasePath = genOutputPath(meta);

        doGenerator(meta, outputBasePath);

    }

    /**
     * 执行代码生成器的核心方法
     * 该方法协调整个代码生成过程，包括复制源文件、生成代码文件、构建JAR包和脚本等步骤
     *
     * @param meta           包含项目元数据的对象，如项目名称、包名等信息
     * @param outputBasePath 输出文件的基础路径
     * @throws TemplateException 当模板处理出现问题时抛出
     * @throws IOException       当文件操作出现问题时抛出
     */
    protected void doGenerator(Meta meta, String outputBasePath) throws TemplateException, IOException {
        // 将原始项目模板路径复制到目标路径的.source目录下
        String sourceOutputPath = copySourceFile(meta, outputBasePath);

        // 复制代码文件方法，将生成的代码文件复制到指定目录
        copyCodeFile(meta, outputBasePath);

        // 构建jar包，将项目打包成可执行的jar文件
        String jarPath = buildJar(outputBasePath, meta);

        // 封装脚本，生成运行jar包所需的shell脚本
        String shellOutputFilePath = buildScript(outputBasePath, jarPath);

        // 制作精装版 代码生成器，整合所有生成的文件，形成最终的发布版本
        buildDist(outputBasePath, sourceOutputPath, jarPath, shellOutputFilePath);

        // 保留其他需要生成的内容，各子类根据需求生成
        otherGenerator(meta);
    }

    /**
     * 这是一个抽象的受保护方法，用于生成其他内容
     * 该方法需要在子类中被实现，用于处理特定的元数据生成逻辑
     *
     * @param meta 包含需要处理的元数据信息
     */
    protected abstract void otherGenerator(Meta meta);

    /**
     * 生成输出路径的方法
     * 根据元数据中的配置生成完整的输出路径，如果路径不存在则创建
     *
     * @param meta 元数据对象，包含文件配置等信息
     * @return 返回生成的完整输出路径字符串
     */
    protected String genOutputPath(Meta meta) {
        // 获取当前项目的根目录路径
        String rootPath = System.getProperty("user.dir"); // 项目根目录
        // 从元数据中获取配置的基础输出路径
        String outputBasePath = meta.getFileConfig().getOutputPath();
        // 输出路径
        outputBasePath = rootPath + File.separator + outputBasePath;

        if (!FileUtil.exist(outputBasePath)) {
            FileUtil.mkdir(outputBasePath);
        }
        return outputBasePath;
    }

    /**
     * 构建分发目录，将源代码、jar包和脚本文件复制到指定位置
     * 创建一个包含所有必要文件的分发目录，包括源代码、JAR包和运行脚本
     *
     * @param outputBasePath      基础输出路径
     * @param sourceOutputPath    源代码输出路径
     * @param jarPath             jar包路径
     * @param shellOutputFilePath shell脚本输出路径
     */
    protected void buildDist(String outputBasePath, String sourceOutputPath, String jarPath, String shellOutputFilePath) {
        // 创建分发目录，基础路径加上"-dist"后缀
        String distOutputRootPath = outputBasePath + "-dist";
        // .source生成代码模板路径
        FileUtil.copy(sourceOutputPath, distOutputRootPath, true);

        // target文件路径生成
        String distTargetRootPath = distOutputRootPath + File.separator + "target";
        if (!FileUtil.exist(distTargetRootPath)) {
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

    /**
     * 构建脚本的方法
     * 生成运行JAR包所需的shell脚本和批处理文件
     *
     * @param outputBasePath 输出基础路径
     * @param jarPath        JAR文件路径
     * @return 返回生成的脚本字符串
     */
    protected String buildScript(String outputBasePath, String jarPath) {
        // 调用ScriptGenerator的doGenerator方法生成脚本
        return ScriptGenerator.doGenerator(outputBasePath, jarPath);
    }

    /**
     * 构建JAR文件的方法
     *
     * @param outputBasePath 输出的基础路径，用于指定JAR文件的生成位置
     */
    protected String buildJar(String outputBasePath, Meta meta) {
        String jarName = String.format("%s-%s-SNAPSHOT-jar-with-dependencies.jar", meta.getName(), meta.getVersion());
        String jarPath = "target/" + jarName;
        // 调用JarGenerator类的doGenerator方法来实际执行JAR文件的生成
        // 将传入的outputBasePath参数传递给该方法
        JarGenerator.doGenerator(outputBasePath);
        return jarPath;
    }

    /**
     * 复制代码文件方法
     * 根据元数据信息，从模板文件生成目标代码文件
     *
     * @param meta           包含项目元数据的对象
     * @param outputBasePath 输出文件的基础路径
     */
    protected void copyCodeFile(Meta meta, String outputBasePath) throws TemplateException, IOException {
        // 读取 resources 目录，获取模板文件的基础路径
        ClassPathResource classPathResource = new ClassPathResource("");
        String inputResourcePath = classPathResource.getAbsolutePath();

        // Java包的路径转换，将点分隔的包名转换为斜杠分隔的路径
        // com.ydjStudy -> com/ydjStudy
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
    }

    /**
     * 复制源文件到指定输出路径
     *
     * @param meta           包含文件配置的元数据对象
     * @param outputBasePath 输出的基础路径
     * @return 返回复制后的源文件输出路径
     */
    protected String copySourceFile(Meta meta, String outputBasePath) {
        // 获取配置的源文件根路径
        String sourceRootPath = meta.getFileConfig().getSourceRootPath();
        // 构建源文件输出路径，在基础路径下添加.source目录
        String sourceOutputPath = outputBasePath + File.separator + ".source";
        // 使用Hutool工具类复制源文件
        StaticFileGenerator.copyByHutool(sourceRootPath, sourceOutputPath);
        // 返回源文件输出路径
        return sourceOutputPath;
    }
}
