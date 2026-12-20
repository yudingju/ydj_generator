package com.ydj.maker.generator;

import com.ydj.maker.meta.Meta;

public class MainGenerator extends MainTemplateGenerator {

    /**
     * 构建分发版本的方法
     *
     * @param outputBasePath      输出基础路径
     * @param sourceOutputPath    源代码输出路径
     * @param jarPath             JAR文件路径
     * @param shellOutputFilePath Shell脚本输出文件路径
     */
    @Override    // 重写父类方法的注解
    protected void buildDist(String outputBasePath, String sourceOutputPath, String jarPath, String shellOutputFilePath) {
        System.out.println("不需要精简版");    // 输出提示信息，表明不需要构建精简版本
    }

    @Override
    protected void otherGenerator(Meta meta) {
        System.out.println("我不想实现");
    }
}
