package com.ydj.cli.command;

import cn.hutool.core.util.ReflectUtil;
import com.ydj.generator.model.MainTemplateConfig;
import picocli.CommandLine;

import java.lang.reflect.Field;

/**
 * ConfigCommand类是一个命令行命令类，用于查看参数信息。
 * 它实现了Runnable接口，可以被命令行框架调用执行。
 */
@CommandLine.Command(name = "config", description = "查看参数信息", mixinStandardHelpOptions = true)
public class ConfigCommand implements Runnable {
    /**
     * 实现Runnable接口的run方法，当命令被调用时执行。
     * 该方法会输出MainTemplateConfig类的所有字段信息，包括字段名称和字段类型。
     */
    @Override
    public void run() {
        // 打印标题信息
        System.out.println("查看参数信息");
        System.out.println("------------------");
        // 使用反射获取MainTemplateConfig类的所有字段
        Field[] fields = ReflectUtil.getFields(MainTemplateConfig.class);
        // 遍历所有字段并打印字段名称和类型
        for (int i = 0; i < fields.length; i++) {
            System.out.println("字段名称：" + fields[i].getName() + " 字段类型：" + fields[i].getType());
        }
        // 打印结束分隔线
        System.out.println("------------------");
    }
}
