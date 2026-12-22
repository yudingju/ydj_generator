package com.ydj.maker.template.model;

import lombok.Builder;
import lombok.Data;

/**
 * 文件过滤配置类
 * 使用@Data和@Builder注解简化getter/setter和构建器模式的创建
 */
@Data
@Builder
public class FileFilterConfig {

    /**
     * 过滤范围
     * 用于指定过滤操作应用的范围，如文件名、文件类型等
     */
    private String range;

    /**
     * 过滤规则
     * 定义过滤的具体规则，如包含、排除、正则表达式等
     */
    private String rule;

    /**
     * 过滤值
     * 根据规则进行匹配的具体值，如".txt"、"test"等
     */
    private String value;

}
