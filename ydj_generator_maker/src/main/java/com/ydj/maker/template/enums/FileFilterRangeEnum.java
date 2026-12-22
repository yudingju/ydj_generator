package com.ydj.maker.template.enums;

import cn.hutool.core.util.ObjectUtil;
import lombok.Getter;

/**
 * 文件过滤范围枚举
 * 该枚举用于定义文件过滤的范围，包括按文件名称和文件内容进行过滤
 */
@Getter
public enum FileFilterRangeEnum {

    // 文件名称过滤选项
    FILE_NAME("文件名称", "fileName"),
    // 文件内容过滤选项
    FILE_CONTENT("文件内容", "fileContent");

    // 枚举显示的文本描述
    private final String text;

    // 枚举对应的值
    private final String value;

    /**
     * 枚举构造函数
     *
     * @param text  枚举的文本描述
     * @param value 枚举对应的值
     */
    FileFilterRangeEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

    /**
     * 根据 value 获取枚举
     * 该方法用于通过枚举的value值来获取对应的枚举实例
     *
     * @param value 枚举的值
     * @return 对应的枚举实例，如果找不到则返回null
     */
    public static FileFilterRangeEnum getEnumByValue(String value) {
        // 检查输入值是否为空
        if (ObjectUtil.isEmpty(value)) {
            return null;
        }
        // 遍历所有枚举值进行匹配
        for (FileFilterRangeEnum anEnum : FileFilterRangeEnum.values()) {
            if (anEnum.value.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }
}
