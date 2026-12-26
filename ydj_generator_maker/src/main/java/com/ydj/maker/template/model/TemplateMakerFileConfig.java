package com.ydj.maker.template.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 模板制作文件配置类
 * 用于存储模板制作过程中的文件配置信息
 */
@Data
public class TemplateMakerFileConfig {

    /**
     * 文件信息配置列表
     * 存储所有需要处理的文件及其相关配置
     */
    private List<FileInfoConfig> files;

    private FileGroupConfig fileGroupConfig;

    /**
     * 文件信息配置内部类
     * 用于描述单个文件的路径和过滤规则
     */
    @NoArgsConstructor
    @Data
    public static class FileInfoConfig {

        /**
         * 文件路径
         * 指定文件的完整路径或相对路径
         */
        private String path;

        /**
         * 文件过滤器配置
         */
        private String condition;

        /**
         * 文件过滤器配置列表
         * 用于定义对文件进行过滤的规则集合
         */
        private List<FileFilterConfig> filterConfigList;
    }

    @Data
    public static class FileGroupConfig {
        private String groupKey;
        private String groupName;
        private String condition;

    }
}
