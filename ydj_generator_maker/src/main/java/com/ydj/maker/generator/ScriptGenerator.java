package com.ydj.maker.generator;

import cn.hutool.core.io.FileUtil;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.Set;

public class ScriptGenerator {
    public static String doGenerator(String outputPath, String jarPath) {
        outputPath = outputPath + File.separator + "generator";
        // windows脚本
        StringBuilder sb = new StringBuilder();
        // @echo off
        // java -jar target/ydj-generator-maker-1.0-SNAPSHOT-jar-with-dependencies.jar "%*"
        sb.append("@echo off ").append("\n");
        sb.append(String.format("java -jar %s %%*", jarPath)).append("\n");
        FileUtil.writeBytes(sb.toString().getBytes(StandardCharsets.UTF_8), outputPath + ".bat");

        // linux脚本
        // #!/bin/bash
        // java -jar target/ydj-generator-maker-1.0-jar-with-denpendcies.jar "$@"
        sb = new StringBuilder();
        sb.append("#!/bin/bash").append("\n");
        sb.append(String.format("java -jar %s \"$@\"", jarPath)).append("\n");
        FileUtil.writeBytes(sb.toString().getBytes(StandardCharsets.UTF_8), outputPath + ".sh");
        // 在window环境下没有文件权限，添加可执行权限
        Set<PosixFilePermission> permissions = PosixFilePermissions.fromString("rwxrwxrwx");
        try {
            Files.setPosixFilePermissions(Paths.get(outputPath), permissions);
        } catch (Exception e) {

        }
        return outputPath;
    }
}
