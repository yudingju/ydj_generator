package com.ydj.maker.meta.enums;

/**
 * 枚举类：GenerateTypeEnum
 * 用于定义生成类型的枚举，包含静态生成和动态生成两种类型
 */
public enum FileGenerateTypeEnum {

    /**
     * 静态生成类型
     * 对应的编码为 "static"
     */
    STATIC("static"),
    /**
     * 动态生成类型
     * 对应的编码为 "dynamic"
     */
    DYNAMIC("dynamic");

    /**
     * 存储生成类型对应的编码
     */
    private String code;

    /**
     * 构造方法
     *
     * @param code 生成类型对应的编码
     */
    FileGenerateTypeEnum(String code) {
        this.code = code;
    }

    /**
     * 获取生成类型对应的编码
     *
     * @return 返回生成类型对应的编码
     */
    public String getCode() {
        return code;
    }
}
