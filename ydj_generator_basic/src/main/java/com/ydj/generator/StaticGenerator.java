package com.ydj.generator;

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
            File descOutPutFile = new File(descFile, inputFileName);
            if (!descOutPutFile.exists()) { // 判断文件是否存在
                descOutPutFile.mkdirs(); // 文件目录步存在则创建该文件夹目录
            }
            // 获取文件夹子目录或文件
            File[] files = inputFile.listFiles();
            if (files.length == 0) { // 没有子文件或目录，直接结束
                return;
            }
            for (int i = 0; i < files.length; i++) {
                copyFileByRecursive(files[i], descOutPutFile);
            }

        } else {
            Files.copy(inputFile.toPath(), descFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
//            FileUtil.copy(inputFile, descFile, true);
        }

    }
}
