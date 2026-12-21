package com.ydj.maker.model;

import lombok.Data;

/**
 * 动态模版配置
 */
@Data
public class DataModel {

    /**
     * 是否生成循环
     */
    public boolean loop;


    /**
     * 是否开源GIT
     */
    public boolean needGit;

    /**
     * 核心模板
     */
    public MainTemplate mainTemplate = new MainTemplate();

    @Data
    public static class MainTemplate {
        /**
         * 作者注释
         */
        public String author = "ydj";

        /**
         * 输出信息
         */
        public String outputText = "Sum = ";
    }

}
