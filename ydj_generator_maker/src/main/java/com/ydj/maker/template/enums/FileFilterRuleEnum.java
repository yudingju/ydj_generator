package com.ydj.maker.template.enums;

import cn.hutool.core.util.ObjectUtil;
import lombok.Getter;

/**
 * 文件过滤规则枚举
 * 定义了文件过滤的几种规则类型：包含、前缀匹配、后缀匹配、正则和相等
 */
@Getter
public enum FileFilterRuleEnum {


    // 枚举常量定义，每个常量包含显示文本和对应的值
    CONTAINS("包含", "contains"),    // 包含规则：检查文件名是否包含指定字符串
    STARTS_WITH("前缀匹配", "startsWith"),  // 前缀匹配规则：检查文件名是否以指定字符串开头
    ENDS_WITH("后缀匹配", "endsWith"),    // 后缀匹配规则：检查文件名是否以指定字符串结尾
    REGEX("正则", "regex"),          // 正则规则：使用正则表达式匹配文件名
    EQUALS("相等", "equals");        // 相等规则：检查文件名是否与指定字符串完全相同

    // 枚举的显示文本，用于界面展示
    private final String text;

    // 枚举的值，用于程序内部处理
    private final String value;

    /**
     * 枚举构造函数
     *
     * @param text  显示文本，用于界面展示
     * @param value 枚举值，用于程序内部处理
     */
    FileFilterRuleEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

    /**
     * 根据 value 获取枚举
     *
     * @param value
     * @return
     */
    public static FileFilterRuleEnum getEnumByValue(String value) {
        if (ObjectUtil.isEmpty(value)) {
            return null;
        }
        for (FileFilterRuleEnum anEnum : FileFilterRuleEnum.values()) {
            if (anEnum.value.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }
}
