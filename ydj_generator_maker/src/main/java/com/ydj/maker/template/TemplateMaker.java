package com.ydj.maker.template;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.ydj.maker.meta.Meta;
import com.ydj.maker.meta.enums.FileGenerateTypeEnum;
import com.ydj.maker.meta.enums.FileTypeEnum;
import com.ydj.maker.template.enums.FileFilterRangeEnum;
import com.ydj.maker.template.enums.FileFilterRuleEnum;
import com.ydj.maker.template.model.FileFilterConfig;
import com.ydj.maker.template.model.TemplateMakerFileConfig;
import org.apache.commons.collections4.map.HashedMap;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * ACM示例模板生成器
 * 用于创建和管理ACM竞赛的代码模板
 */
public class TemplateMaker {

    /**
     * 程序入口方法
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // 一、输入信息
        // 1. 输入项目基本信息
        String name = "Spring Boot"; // 项目名称
        String description = "Spring Boot 示例模板生成器"; // 项目描述

        // 1. 构造配置参数
        Meta meta = new Meta(); // 创建元数据对象
        meta.setName(name); // 设置项目名称
        meta.setDescription(description); // 设置项目描述

        // 2. 指定原始项目路径
        String projectPath = System.getProperty("user.dir"); // 获取当前工作目录
        String originProjectPath = projectPath + File.separator + "ydj_generator_demo_project/springboot-init"; // 原始项目路径

        String fileInputPath1 = "src/main/java/com/ydj/springbootinit/common"; // 输入文件路径
        String fileInputPath2 = "src/main/java/com/ydj/springbootinit/controller"; // 输入文件路径

        TemplateMakerFileConfig templateMakerFileConfig = new TemplateMakerFileConfig();

        TemplateMakerFileConfig.FileInfoConfig fileInfoConfig1 = new TemplateMakerFileConfig.FileInfoConfig();
        fileInfoConfig1.setPath(fileInputPath1);
        List<FileFilterConfig> fileFilterConfigList = new ArrayList<>();
        FileFilterConfig.builder()
                .range(FileFilterRangeEnum.FILE_NAME.getValue())
                .rule(FileFilterRuleEnum.CONTAINS.getValue())
                .value("Base")
                .build();
        fileInfoConfig1.setFilterConfigList(fileFilterConfigList);

        TemplateMakerFileConfig.FileInfoConfig fileInfoConfig2 = new TemplateMakerFileConfig.FileInfoConfig();
        fileInfoConfig2.setPath(fileInputPath2);

        templateMakerFileConfig.setFiles(Arrays.asList(fileInfoConfig1, fileInfoConfig2));

        // 设置分组配置
        TemplateMakerFileConfig.FileGroupConfig fileGroupConfig = new TemplateMakerFileConfig.FileGroupConfig();
        fileGroupConfig.setGroupKey("test");
        fileGroupConfig.setGroupName("测试分组");
        fileGroupConfig.setCondition("outputText");
        templateMakerFileConfig.setFileGroupConfig(fileGroupConfig);

        // 3. 输入模型参数信息
        Meta.ModelConfig.ModelInfo modelInfo = new Meta.ModelConfig.ModelInfo(); // 创建模型信息对象
//        modelInfo.setFieldName("outputText"); // 设置字段名
//        modelInfo.setType("String"); // 设置字段类型
//        modelInfo.setDefaultValue("sum = "); // 设置默认值

        modelInfo.setFieldName("className"); // 设置字段名
        modelInfo.setType("String"); // 设置字段类型
        modelInfo.setDefaultValue(""); // 设置默认值

//        String searchStr = "Sum: "; // 需要替换的字符串
        String searchStr = "BaseResponse"; // 需要替换的字符串
        // 复制目录并生成模板
        long id = makeTempalte(meta, originProjectPath, templateMakerFileConfig, modelInfo, searchStr, 1L);
        System.out.println("id:" + id); // 输出生成的ID
    }


    /**
     * 制作模板方法
     * 根据传入的元数据、项目路径等信息生成模板
     *
     * @param meta              元数据对象，包含模板的基本信息
     * @param originProjectPath 原始项目路径
     * @param inputFilePathList 输入文件路径列表
     * @param modelInfo         模型配置信息
     * @param searchStr         搜索字符串，用于模板替换
     * @param id                模板ID，如果为null则生成新的ID
     * @return 返回使用的模板ID
     */
    public static long makeTempalte(Meta meta, String originProjectPath, TemplateMakerFileConfig templateMakerFileConfig, Meta.ModelConfig.ModelInfo modelInfo,
                                    String searchStr, Long id) {

        // 如果没有传入id,则新生成一个id
        if (id == null) {
            id = IdUtil.getSnowflakeNextId(); // 雪花算法获取唯一id
        }

        // 复制目录
        String projectPath = System.getProperty("user.dir"); // 获取当前工作目录
        String tempDirPath = projectPath + File.separator + ".temp"; // 临时目录路径
        String templatePath = tempDirPath + File.separator + id; // 模板目录路径

        // 判断是否为首次制作，
        // 如果是首次制作，则复制原始项目到临时目录
        if (!FileUtil.exist(templatePath)) {
            FileUtil.mkdir(templatePath); // 创建模板目录
            FileUtil.copy(originProjectPath, templatePath, true); // 复制原始项目到模板目录
        }

        // 输入文件信息
        String sourceRootPath = templatePath + File.separator + FileUtil.getLastPathEle(Paths.get(originProjectPath)).toString();
        System.out.println("sourceRootPath:" + sourceRootPath);

        // 注意 win 系统需要对路径进行转义
        sourceRootPath = sourceRootPath.replaceAll("\\\\", "/");

        // 二、使用字符串替换，生成模板文件
        List<Meta.FileConfig.FileInfo> fileInfoList = new ArrayList<>();

        List<TemplateMakerFileConfig.FileInfoConfig> fileInfoConfigList = templateMakerFileConfig.getFiles();
        for (TemplateMakerFileConfig.FileInfoConfig fileInfoConfig : fileInfoConfigList) {
            String inputPath = fileInfoConfig.getPath();

            // 如果填的是相对路径，要改为绝对路径
            if (!inputPath.startsWith(sourceRootPath)) {
                inputPath = sourceRootPath + File.separator + inputPath; // 输入文件绝对路径
            }

            // 文件过滤器过滤后，只有文件，没有目录
            List<File> fileList = FileFilter.doFilter(inputPath, fileInfoConfig.getFilterConfigList());
            for (File file : fileList) {
                Meta.FileConfig.FileInfo fileInfo = makeFileTemplate(modelInfo, searchStr, sourceRootPath, file);
                fileInfoList.add(fileInfo);
            }

            // 如果输入的路径是目录
            /*if (FileUtil.isDirectory(inputPath)) {
                List<File> files = FileUtil.loopFiles(inputFileAbsolutePath);
                for (File file : files) {
                    Meta.FileConfig.FileInfo fileInfo = makeFileTemplate(modelInfo, searchStr, sourceRootPath, file);
                    fileInfoList.add(fileInfo);
                }
            } else {
                // 输入的路径是文件
                Meta.FileConfig.FileInfo fileInfo = makeFileTemplate(modelInfo, searchStr, sourceRootPath, new File(inputFileAbsolutePath));
                fileInfoList.add(fileInfo);
            }*/
        }

        // 如果是文件组
        TemplateMakerFileConfig.FileGroupConfig fileGroupConfig = templateMakerFileConfig.getFileGroupConfig();
        if (fileGroupConfig != null) {
            String condition = fileGroupConfig.getCondition();
            String groupKey = fileGroupConfig.getGroupKey();
            String groupName = fileGroupConfig.getGroupName();

            // 新增分组配置
            Meta.FileConfig.FileInfo groupFileInfo = new Meta.FileConfig.FileInfo();
            groupFileInfo.setType(FileTypeEnum.GROUP.getCode());
            groupFileInfo.setCondition(condition);
            groupFileInfo.setGroupKey(groupKey);
            groupFileInfo.setGroupName(groupName);
            // 文件全放到一个分组内
            groupFileInfo.setFiles(fileInfoList);
            fileInfoList = new ArrayList<>();
            fileInfoList.add(groupFileInfo);
        }


        // 三、生成配置文件
        // 元数据文件输出路径
        String metaOutputPath = sourceRootPath + File.separator + "meta.json";

        // 如果已有meta文件，说明不是首次制作，则在meta的基础上修改
        if (FileUtil.exist(metaOutputPath)) { // 读取已有元数据
            Meta oldMeta = JSONUtil.toBean(FileUtil.readUtf8String(metaOutputPath), Meta.class); // 复制属性
            BeanUtil.copyProperties(meta, oldMeta, CopyOptions.create().ignoreNullValue());
            meta = oldMeta;

            // 追加配置参数
            List<Meta.FileConfig.FileInfo> files = meta.getFileConfig().getFiles(); // 添加文件信息
            files.addAll(fileInfoList);
            List<Meta.ModelConfig.ModelInfo> models = meta.getModelConfig().getModels(); // 添加模型信息
            models.add(modelInfo);

            // 配置去重
            meta.getFileConfig().setFiles(distinctFiles(files)); // 文件信息去重
            meta.getModelConfig().setModels(distinctModels(models)); // 模型信息去重
        } else {
            // 首次制作，创建新的元数据配置
            Meta.FileConfig fileConfig = new Meta.FileConfig();
            meta.setFileConfig(fileConfig); // 设置源根路径
            fileConfig.setSourceRootPath(sourceRootPath);
            List<Meta.FileConfig.FileInfo> fileInfos = new ArrayList<>();
            fileConfig.setFiles(fileInfos); // 添加文件信息
            fileInfos.addAll(fileInfoList);

            Meta.ModelConfig modelConfig = new Meta.ModelConfig();
            meta.setModelConfig(modelConfig);
            List<Meta.ModelConfig.ModelInfo> modelInfoList = new ArrayList<>();
            modelConfig.setModels(modelInfoList); // 添加模型信息
            modelInfoList.add(modelInfo);
        }

        // 输出元信息文件
        FileUtil.writeUtf8String(JSONUtil.toJsonPrettyStr(meta), metaOutputPath);
        // 返回使用的id值
        return id;
    }


    // 文件去重
    public static List<Meta.FileConfig.FileInfo> distinctFiles(List<Meta.FileConfig.FileInfo> files) {
        // 有分组的，以组为单位划分
        Map<String, List<Meta.FileConfig.FileInfo>> groupKeyFileInfoListMap = files.stream().
                filter(fileInfo -> StrUtil.isNotBlank(fileInfo.getGroupKey()))
                .collect(Collectors.groupingBy(Meta.FileConfig.FileInfo::getGroupKey));

        // 同组内合并
        Map<String, Meta.FileConfig.FileInfo> groupKeyMergedFileInfoListMap = new HashedMap<>();
        for (Map.Entry<String, List<Meta.FileConfig.FileInfo>> entry : groupKeyFileInfoListMap.entrySet()) {
            List<Meta.FileConfig.FileInfo> tempFileInfoList = entry.getValue();
            List<Meta.FileConfig.FileInfo> newFileInfoList = new ArrayList<>(tempFileInfoList.stream().
                    flatMap(fileInfo -> fileInfo.getFiles().stream()).
                    collect(Collectors.toMap(Meta.FileConfig.FileInfo::getInputPath, o -> o, (e, r) -> r)).values());

            // 使用新的group配置
            Meta.FileConfig.FileInfo newFileInfo = CollUtil.getLast(tempFileInfoList);
            newFileInfo.setFiles(newFileInfoList);
            String groupKey = entry.getKey();
            groupKeyMergedFileInfoListMap.put(groupKey, newFileInfo);
        }

        // 将文件分组添加到结果列表
        List<Meta.FileConfig.FileInfo> resultList = new ArrayList<>(groupKeyMergedFileInfoListMap.values());

        // 将未分组的文件添加到结果列表
        List<Meta.FileConfig.FileInfo> noGroupFileInfoList = files.stream().filter(fileInfo -> StrUtil.isBlank(fileInfo.getGroupKey()))
                .collect(Collectors.toList());
        resultList.addAll(new ArrayList<>(noGroupFileInfoList.stream()
                .collect(
                    Collectors.toMap(Meta.FileConfig.FileInfo::getInputPath, o -> o, (e, r) -> r
                    )
                 ).values()));

        return resultList;
    }

    // 模型信息去重
    public static List<Meta.ModelConfig.ModelInfo> distinctModels(List<Meta.ModelConfig.ModelInfo> files) {
        ArrayList<Meta.ModelConfig.ModelInfo> modelInfos = new ArrayList<>(files.stream().collect(Collectors.toMap(Meta.ModelConfig.ModelInfo::getFieldName, a -> a, (k1, k2) -> k2)).values());
        return modelInfos;
    }


    /**
     * 制作文件模板的方法
     *
     * @param modelInfo      模型配置信息
     * @param searchStr      要被替换的字符串
     * @param sourceRootPath 源根路径
     * @param inputFile      输入文件
     * @return 文件配置信息对象
     */
    private static Meta.FileConfig.FileInfo makeFileTemplate(Meta.ModelConfig.ModelInfo modelInfo, String searchStr,
                                                             String sourceRootPath, File inputFile) {
        // 要挖坑的文件绝对路径（用于制作模板）
        // 注意 win 系统需要对路径进行转义
        String fileInputAbsolutePath = inputFile.getAbsolutePath().replaceAll("\\\\", "/"); // 获取输入文件的绝对路径并进行路径分隔符统一
        String fileOutputAbsolutePath = fileInputAbsolutePath + ".ftl"; // 设置输出文件的绝对路径（添加.ftl后缀）

        // 文件输入输出相对路径（用于生成配置）
        String fileInputPath = fileInputAbsolutePath.replace(sourceRootPath + "/", ""); // 获取输入文件的相对路径
        String fileOutputPath = fileInputPath + ".ftl"; // 设置输出文件的相对路径（添加.ftl后缀）

        // 使用字符串替换，生成模板文件
        String fileContent; // 用于存储文件内容
        // 如果已有模板文件，说明不是第一次制作，则在模板基础上再次挖坑
        if (FileUtil.exist(fileOutputAbsolutePath)) { // 检查模板文件是否已存在
            fileContent = FileUtil.readUtf8String(fileOutputAbsolutePath); // 读取已存在的模板文件内容
        } else { // 读取原始文件内容
            fileContent = FileUtil.readUtf8String(fileInputAbsolutePath);
        }

        // 生成替换字符串（使用FreeMarker语法）
        String replacement = String.format("${%s}", modelInfo.getFieldName()); // 执行字符串替换
        String newFileContent = StrUtil.replace(fileContent, searchStr, replacement);

        // 文件配置信息 // 创建文件配置信息对象
        Meta.FileConfig.FileInfo fileInfo = new Meta.FileConfig.FileInfo(); // 设置输入路径
        fileInfo.setInputPath(fileInputPath); // 设置输出路径
        fileInfo.setOutputPath(fileOutputPath); // 设置文件类型
        fileInfo.setType(FileTypeEnum.FILE.getCode()); // 设置生成类型

        if (newFileContent.equals(fileContent)) { // 如果文件内容没有变化，则说明没有挖坑，则设置为静态文件
            fileInfo.setOutputPath(fileInputPath);
            fileInfo.setGenerateType(FileGenerateTypeEnum.STATIC.getCode()); // 返回文件配置信息对象
        } else {
            fileInfo.setGenerateType(FileGenerateTypeEnum.DYNAMIC.getCode()); // 返回文件配置信息对象
            // 输出模板文件 // 将处理后的内容写入模板文件
            FileUtil.writeUtf8String(newFileContent, fileOutputAbsolutePath);
        }
        return fileInfo;
    }

}
