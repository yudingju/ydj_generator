package com.ydj.maker.meta.enums;

/**
 * 文件类型枚举类
 * 用于区分文件和目录两种类型
 */
public enum FileTypeEnum {

    // 文件类型枚举实例
    FILE("文件", "file"),  // 文件类型
    DIR("目录", "dir"),    // 目录类型
    GROUP("分组", "group");    // 分组类型
    // 枚举实例的描述信息
    private String desc;
    // 枚举实例的编码值
    private String code;

    /**
     * 枚举构造函数
     *
     * @param desc 枚举描述
     * @param code 枚举编码
     */
    FileTypeEnum(String desc, String code) {
        this.desc = desc;
        this.code = code;
    }

    /**
     * 获取枚举描述
     *
     * @return 枚举的描述信息
     */
    public String getDesc() {
        return desc;
    }

    /**
     * 获取枚举编码
     *
     * @return 枚举的编码值
     */
    public String getCode() {
        return code;
    }
}
