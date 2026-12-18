package com.ydj.maker.generator;

import java.io.*;

public class JarGenerator {

    public static void doGenerator(String projectDir) {

        String winMvnCommand = "mvn.cmd clean package -Dmaven.test.skip=true";
        String otherMvnCommand = "mvn clean package -Dmaven.test.skip=true";

        String command = System.getProperty("os.name").toLowerCase().contains("win") ? winMvnCommand : otherMvnCommand;

        ProcessBuilder processBuilder = new ProcessBuilder(command.split(" "));
        processBuilder.directory(new File(projectDir));


        try {
            Process process = processBuilder.start();
            // 读取命令行输出
            InputStream inputStream = process.getInputStream();
            new BufferedReader(new InputStreamReader(inputStream)).lines().forEach(System.out::println);

            int exitCode = process.waitFor();
            System.out.println("命令退出码: " + exitCode);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }


    }

    public static void main(String[] args) {
        doGenerator("E:\\code_study\\ydj_generator\\generated");
    }
}
