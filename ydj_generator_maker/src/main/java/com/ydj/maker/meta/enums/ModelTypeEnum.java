package com.ydj.maker.meta.enums;

/**
 * 枚举类ModelTypeEnum，用于定义模型类型
 * 包含字符串和布尔值两种类型
 */
public enum ModelTypeEnum {

    // 字符串类型，描述为"字符串"，代码为"String"
    STRING("字符串", "String"),
    // 布尔值类型，描述为"布尔值"，代码为"boolean"
    BOOLEAN("布尔值", "boolean");
    // 私有成员变量，用于存储类型描述
    private String desc;
    // 私有成员变量，用于存储类型代码
    private String code;

    /**
     * 枚举构造函数
     *
     * @param desc 类型描述
     * @param code 类型代码
     */
    ModelTypeEnum(String desc, String code) {
        this.desc = desc;
        this.code = code;
    }

    /**
     * 获取类型描述
     *
     * @return 返回类型描述字符串
     */
    public String getDesc() {
        return desc;
    }

    /**
     * 获取类型代码
     *
     * @return 返回类型代码字符串
     */
    public String getCode() {
        return code;
    }
}
