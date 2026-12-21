package com.ydj.maker.generator.file;

import com.ydj.maker.model.DataModel;
import freemarker.template.TemplateException;

import java.io.File;
import java.io.IOException;

/**
 * 核心生成器
 */
public class FileGenerator {

    private static DataModel model;

    /**
     * 生成
     *
     * @param model 数据模型
     * @throws TemplateException
     * @throws IOException
     */
    public static void doGenerate(DataModel model) throws TemplateException, IOException {

        String inputRootPath = "E:/code_study/ydj_generator/ydj_generator_demo_project/acm-template_pro";
        String outputRootPath = "E:/code_study/ydj_generator";

        String inputPath;
        String outputPath;

        boolean needGit = model.needGit;
        boolean loop = model.loop;
        String author = model.author;
        String outputText = model.outputText;

        inputPath = new File(inputRootPath, "src/com/ydj/acm/MainTemplate.java.ftl").getAbsolutePath();
        outputPath = new File(outputRootPath, "src/com/ydj/acm/MainTemplate.java").getAbsolutePath();
        DynamicFileGenerator.doGenerator(inputPath, outputPath, model);

        if(needGit){
            inputPath = new File(inputRootPath, "README.md").getAbsolutePath();
            outputPath = new File(outputRootPath, "README.md").getAbsolutePath();
            StaticFileGenerator.copyByHutool(inputPath, outputPath);

            inputPath = new File(inputRootPath, ".gitignore").getAbsolutePath();
            outputPath = new File(outputRootPath, ".gitignore").getAbsolutePath();
            StaticFileGenerator.copyByHutool(inputPath, outputPath);
        }

    }

}

