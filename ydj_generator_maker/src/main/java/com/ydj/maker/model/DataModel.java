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
     * 作者注释
     */
    public String author = "ydj";

    /**
     * 输出信息
     */
    public String outputText = "Sum = ";

    /**
     * 输入信息
     */
    public boolean needGit;

}
