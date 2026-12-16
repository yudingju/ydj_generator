package com.ydj.generator;

import cn.hutool.core.io.FileUtil;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class StaticGenerator {
    public static void main(String[] args) {
        String rootPath = System.getProperty("user.dir");
        System.out.println("rootPath:" + rootPath);
        String inputPath = rootPath + File.separator + "ydj_generator_demo_project" + File.separator + "acm-template";
        String descPath = rootPath + File.separator;
        copyFilesByRecursive(inputPath, descPath);

    }


    /**
     * @param inputPath
     * @param descPath
     */
    public static void copyFilesByRecursive(String inputPath, String descPath) {
        File inputFile = new File(inputPath);
        File descFile = new File(descPath);
        try {
            copyFileByRecursive(inputFile, descFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 递归拷贝文件
     *
     * @param inputFile 源文件
     * @param descFile  目标文件
     */
    public static void copyFileByRecursive(File inputFile, File descFile) throws IOException {
        String inputFileName = inputFile.getName();
        System.out.println("inputFileName：" + inputFileName);
        if (inputFile.isDirectory()) {
            File outPutFile = new File(descFile, inputFileName);
            if (!outPutFile.exists()) { // 判断文件是否存在
                outPutFile.mkdirs(); // 文件目录步存在则创建该文件夹目录
            }
            // 获取文件夹子目录或文件
            File[] files = inputFile.listFiles();
            if (files != null) {
                for (File file : files) {
                    copyFileByRecursive(file, outPutFile);
                }
            }
        } else {

//            Files.copy(inputFile.toPath(), new File(descFile, inputFileName).toPath(), StandardCopyOption.REPLACE_EXISTING);
            FileUtil.copy(inputFile, new File(descFile, inputFileName), true);
        }

    }
}
