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
import com.ydj.maker.template.model.TemplateMakerConfig;
import com.ydj.maker.template.model.TemplateMakerFileConfig;
import com.ydj.maker.template.model.TemplateMakerModelConfig;
import com.ydj.maker.template.model.TemplateMakerOutputConfig;
import org.apache.commons.collections4.map.HashedMap;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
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
       /* // 一、输入信息
        // 1. 输入项目基本信息
        String name = "Spring Boot"; // 项目名称
        String description = "Spring Boot 示例模板生成器"; // 项目描述

        // 1. 构造配置参数
        Meta meta = new Meta(); // 创建元数据对象
        meta.setName(name); // 设置项目名称
        meta.setDescription(description); // 设置项目描述

        // 2. 指定原始项目路径
        String projectPath = System.getProperty("user.dir"); // 获取当前工作目录
        String originProjectPath = new File(projectPath).getParent() + File.separator + "ydj_generator_demo_project/springboot-init"; // 原始项目路径

        String fileInputPath1 = "src/main/java/com/ydj/springbootinit/common"; // 输入文件路径
        String fileInputPath2 = "src/main/java/com/ydj/springbootinit/controller"; // 输入文件路径
        String fileInputPath3 = "src/main/resources/application.yml"; // 输入文件路径

        // 模型参数配置
        TemplateMakerModelConfig templateMakerModelConfig = new TemplateMakerModelConfig();
        TemplateMakerModelConfig.ModelGroupConfig modelGroupConfig = new TemplateMakerModelConfig.ModelGroupConfig();
        modelGroupConfig.setGroupName("数据库配置");
        modelGroupConfig.setGroupKey("mysql");
        templateMakerModelConfig.setModelGroupConfig(modelGroupConfig);

        // 模型配置
        TemplateMakerModelConfig.ModelInfoConfig modelInfoConfig1 = new TemplateMakerModelConfig.ModelInfoConfig();
        modelInfoConfig1.setFieldName("url");
        modelInfoConfig1.setType("String");
        modelInfoConfig1.setDefaultValue("jdbc:mysql://localhost:3306/ydj?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai");
        modelInfoConfig1.setReplaceText("jdbc:mysql://localhost:3306/ydj?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai");

        TemplateMakerModelConfig.ModelInfoConfig modelInfoConfig2 = new TemplateMakerModelConfig.ModelInfoConfig();
        modelInfoConfig2.setFieldName("username");
        modelInfoConfig2.setType("String");
        modelInfoConfig2.setDefaultValue("root");
        modelInfoConfig2.setReplaceText("root");

        List<TemplateMakerModelConfig.ModelInfoConfig> modelInfoConfigList = Arrays.asList(modelInfoConfig1, modelInfoConfig2);
        templateMakerModelConfig.setModels(modelInfoConfigList);

        // 文件配置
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

        TemplateMakerFileConfig.FileInfoConfig fileInfoConfig3 = new TemplateMakerFileConfig.FileInfoConfig();
        fileInfoConfig3.setPath(fileInputPath3);

        templateMakerFileConfig.setFiles(Arrays.asList(fileInfoConfig1, fileInfoConfig2, fileInfoConfig3));

        // 设置分组配置
        TemplateMakerFileConfig.FileGroupConfig fileGroupConfig = new TemplateMakerFileConfig.FileGroupConfig();
        fileGroupConfig.setGroupKey("test");
        fileGroupConfig.setGroupName("测试分组");
        fileGroupConfig.setCondition("outputText");
        templateMakerFileConfig.setFileGroupConfig(fileGroupConfig);

        // 复制目录并生成模板
        long id = makeTemplate(meta, originProjectPath, templateMakerFileConfig, templateMakerModelConfig, 1L);
        System.out.println("id:" + id); // 输出生成的ID*/

    }

    /**
     * 创建模板的方法
     *
     * @param templateMakerConfig 模板制作配置对象，包含创建模板所需的各种配置信息
     * @return 返回创建的模板ID
     */
    public static long makeTemplate(TemplateMakerConfig templateMakerConfig) {
        // 从配置对象中获取模板ID
        Long id = templateMakerConfig.getId();
        // 从配置对象中获取元数据信息
        Meta meta = templateMakerConfig.getMeta();
        // 从配置对象中获取原始项目路径
        String originProjectPath = templateMakerConfig.getOriginProjectPath();
        // 从配置对象中获取文件配置信息
        TemplateMakerFileConfig fileConfig = templateMakerConfig.getFileConfig();
        // 从配置对象中获取模型配置信息
        TemplateMakerModelConfig modelConfig = templateMakerConfig.getModelConfig();
        // 从配置对象中获取输出配置信息
        TemplateMakerOutputConfig outputConfig = templateMakerConfig.getOutputConfig();
        // 调用makeTemplate方法创建模板，传入元数据、项目路径、文件配置、模型配置和ID
        id = makeTemplate(meta, originProjectPath, fileConfig, modelConfig, outputConfig, id);
        // 返回创建的模板ID
        return id;
    }

    /**
     * 制作模板的方法，用于生成模板文件和配置信息
     *
     * @param meta                     元数据对象，包含模板的基本信息
     * @param originProjectPath        原始项目的路径
     * @param templateMakerFileConfig  文件配置信息，用于指定需要制作模板的文件
     * @param templateMakerModelConfig 模型配置信息，用于指定模板中需要替换的模型
     * @param id                       模板的唯一标识，如果为null则自动生成
     * @return 返回使用的模板id值
     */
    public static long makeTemplate(Meta meta, String originProjectPath, TemplateMakerFileConfig templateMakerFileConfig,
                                    TemplateMakerModelConfig templateMakerModelConfig, TemplateMakerOutputConfig templateMakerOutputConfig, Long id) {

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

        // 输入文件信息，获取到项目根目录
        String sourceRootPath = FileUtil.loopFiles(new File(templatePath), 1, null)
                .stream()
                .filter(File::isDirectory)
                .findFirst()
                .orElseThrow(RuntimeException::new)
                .getAbsolutePath();
//        String sourceRootPath =  templatePath + File.separator + FileUtil.getLastPathEle(Paths.get(originProjectPath)).toString();
        System.out.println("sourceRootPath:" + sourceRootPath);

        // 注意 win 系统需要对路径进行转义
        sourceRootPath = sourceRootPath.replaceAll("\\\\", "/");

        // 制作文件模板
        List<Meta.FileConfig.FileInfo> newFileInfoList = makeFileTemplates(templateMakerFileConfig, templateMakerModelConfig, sourceRootPath);

        // 处理模型信息
        List<Meta.ModelConfig.ModelInfo> newModelInfoList = getModelInfoList(templateMakerModelConfig);

        // 三、生成配置文件
        // 元数据文件输出路径
        String metaOutputPath = templatePath + File.separator + "meta.json";

        // 如果已有meta文件，说明不是首次制作，则在meta的基础上修改
        if (FileUtil.exist(metaOutputPath)) { // 读取已有元数据
            Meta oldMeta = JSONUtil.toBean(FileUtil.readUtf8String(metaOutputPath), Meta.class); // 复制属性
            BeanUtil.copyProperties(meta, oldMeta, CopyOptions.create().ignoreNullValue());
            meta = oldMeta;

            // 追加配置参数
            List<Meta.FileConfig.FileInfo> fileInfoList = meta.getFileConfig().getFiles(); // 添加文件信息
            fileInfoList.addAll(newFileInfoList);
            List<Meta.ModelConfig.ModelInfo> modelInfoList = meta.getModelConfig().getModels(); // 添加模型信息
            modelInfoList.addAll(newModelInfoList);

            // 配置去重
            meta.getFileConfig().setFiles(distinctFiles(fileInfoList)); // 文件信息去重
            meta.getModelConfig().setModels(distinctModels(modelInfoList)); // 模型信息去重
        } else {
            // 首次制作，创建新的元数据配置
            Meta.FileConfig fileConfig = new Meta.FileConfig();
            meta.setFileConfig(fileConfig); // 设置源根路径
            fileConfig.setSourceRootPath(sourceRootPath);
            List<Meta.FileConfig.FileInfo> fileInfos = new ArrayList<>();
            fileConfig.setFiles(fileInfos); // 添加文件信息
            fileInfos.addAll(newFileInfoList);

            Meta.ModelConfig modelConfig = new Meta.ModelConfig();
            meta.setModelConfig(modelConfig);
            List<Meta.ModelConfig.ModelInfo> modelInfoList = new ArrayList<>();
            modelConfig.setModels(modelInfoList); // 添加模型信息
            modelInfoList.addAll(newModelInfoList);
        }

        // 2. 额外的输出配置
        if (templateMakerOutputConfig != null) {
            // 文件外层和分组去重
            if (templateMakerOutputConfig.isRemoveGroupFilesFromRoot()) {
                List<Meta.FileConfig.FileInfo> fileInfoList = meta.getFileConfig().getFiles();
                meta.getFileConfig().setFiles(TemplateMakerUtils.removeGroupFilesFromRoot(fileInfoList));
            }
        }

        // 3.输出元信息文件
        FileUtil.writeUtf8String(JSONUtil.toJsonPrettyStr(meta), metaOutputPath);
        // 返回使用的id值
        return id;
    }

    /**
     * 根据模板制作器模型配置获取模型信息列表
     *
     * @param templateMakerModelConfig 模板制作器模型配置对象
     * @return 模型信息列表
     */
    private static List<Meta.ModelConfig.ModelInfo> getModelInfoList(TemplateMakerModelConfig templateMakerModelConfig) {
        // 本次新增的模型配置列表
        List<Meta.ModelConfig.ModelInfo> newModelInfoList = new ArrayList<>();
        // 非空校验
        if (templateMakerModelConfig == null) {
            return newModelInfoList;
        }

        // 获取模板制作器模型配置中的模型列表
        List<TemplateMakerModelConfig.ModelInfoConfig> models = templateMakerModelConfig.getModels();
        if (CollUtil.isEmpty(models)) {
            return newModelInfoList;
        }
        // 将模型信息配置转换为模型信息对象列表
        List<Meta.ModelConfig.ModelInfo> inputModelInfoList = models.stream().map(modelInfoConfig -> {
            Meta.ModelConfig.ModelInfo modelInfo = new Meta.ModelConfig.ModelInfo();
            // 使用BeanUtil复制属性
            BeanUtil.copyProperties(modelInfoConfig, modelInfo);
            return modelInfo;
        }).collect(Collectors.toList());

        // 如果是模型组
        TemplateMakerModelConfig.ModelGroupConfig modelGroupConfig = templateMakerModelConfig.getModelGroupConfig();
        if (modelGroupConfig != null) {
            // 复制变量
            Meta.ModelConfig.ModelInfo groupModelInfo = new Meta.ModelConfig.ModelInfo();
            BeanUtil.copyProperties(modelGroupConfig, groupModelInfo);

            // 模型放到一个分组内
            groupModelInfo.setModels(inputModelInfoList);
            newModelInfoList.add(groupModelInfo);
        } else {
            // 不分组，添加所有的模型信息到列表
            newModelInfoList.addAll(inputModelInfoList);
        }
        return newModelInfoList;
    }


    /**
     * 根据模板配置生成文件模板信息列表
     *
     * @param templateMakerFileConfig  模板文件配置
     * @param templateMakerModelConfig 模板模型配置
     * @param sourceRootPath           源文件根路径
     * @return 生成的文件模板信息列表
     */
    private static List<Meta.FileConfig.FileInfo> makeFileTemplates(TemplateMakerFileConfig templateMakerFileConfig, TemplateMakerModelConfig templateMakerModelConfig, String sourceRootPath) {
        List<Meta.FileConfig.FileInfo> newFileInfoList = new ArrayList<>(); // 创建新的文件信息列表
        // 非空校验
        if (templateMakerFileConfig == null) {
            return newFileInfoList;
        }

        List<TemplateMakerFileConfig.FileInfoConfig> fileInfoConfigList = templateMakerFileConfig.getFiles();
        if (CollUtil.isEmpty(fileInfoConfigList)) {
            return newFileInfoList;
        }

        // 遍历文件信息配置列表
        for (TemplateMakerFileConfig.FileInfoConfig fileInfoConfig : fileInfoConfigList) {
            String inputFilePath = fileInfoConfig.getPath(); // 获取输入文件路径

            // 如果填的是相对路径，要改为绝对路径
            if (!inputFilePath.startsWith(sourceRootPath)) {
                inputFilePath = sourceRootPath + File.separator + inputFilePath; // 输入文件绝对路径
            }

            // 文件过滤器过滤后，只有文件，没有目录
            List<File> fileList = FileFilter.doFilter(inputFilePath, fileInfoConfig.getFilterConfigList());

            // 过滤掉已经生成的ftl文件模板
            fileList = fileList.stream().filter(file -> !file.getAbsolutePath().endsWith(".ftl")).collect(Collectors.toList());
            // 遍历过滤后的文件列表，为每个文件创建文件模板信息
            for (File file : fileList) {
                Meta.FileConfig.FileInfo fileInfo = makeFileTemplate(templateMakerModelConfig, sourceRootPath, file, fileInfoConfig);
                newFileInfoList.add(fileInfo); // 将生成的文件模板信息添加到新列表中
            }
        }

        // 如果是文件组
        TemplateMakerFileConfig.FileGroupConfig fileGroupConfig = templateMakerFileConfig.getFileGroupConfig();
        if (fileGroupConfig != null) {
            String condition = fileGroupConfig.getCondition();
            String groupKey = fileGroupConfig.getGroupKey();
            String groupName = fileGroupConfig.getGroupName();

            // 新增分组配置
            Meta.FileConfig.FileInfo groupFileInfo = new Meta.FileConfig.FileInfo();
            groupFileInfo.setType(FileTypeEnum.GROUP.getValue());
            groupFileInfo.setCondition(condition);
            groupFileInfo.setGroupKey(groupKey);
            groupFileInfo.setGroupName(groupName);
            // 文件全放到一个分组内
            groupFileInfo.setFiles(newFileInfoList);
            newFileInfoList = new ArrayList<>();
            newFileInfoList.add(groupFileInfo);
        }

        return newFileInfoList; // 返回生成的文件模板信息列表
    }


    // 文件去重
    private static List<Meta.FileConfig.FileInfo> distinctFiles(List<Meta.FileConfig.FileInfo> files) {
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
                    collect(Collectors.toMap(Meta.FileConfig.FileInfo::getOutputPath, o -> o, (e, r) -> r)).values());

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
                        Collectors.toMap(Meta.FileConfig.FileInfo::getOutputPath, o -> o, (e, r) -> r
                        )
                ).values()));

        return resultList;
    }

    /**
     * 模型去重
     *
     * @param modelInfoList
     * @return
     */
    private static List<Meta.ModelConfig.ModelInfo> distinctModels(List<Meta.ModelConfig.ModelInfo> modelInfoList) {
        // 策略：同分组内模型 merge，不同分组保留

        // 1. 有分组的，以组为单位划分
        Map<String, List<Meta.ModelConfig.ModelInfo>> groupKeyModelInfoListMap = modelInfoList
                .stream()
                .filter(modelInfo -> StrUtil.isNotBlank(modelInfo.getGroupKey()))
                .collect(
                        Collectors.groupingBy(Meta.ModelConfig.ModelInfo::getGroupKey)
                );


        // 2. 同组内的模型配置合并
        // 保存每个组对应的合并后的对象 map
        Map<String, Meta.ModelConfig.ModelInfo> groupKeyMergedModelInfoMap = new HashMap<>();
        for (Map.Entry<String, List<Meta.ModelConfig.ModelInfo>> entry : groupKeyModelInfoListMap.entrySet()) {
            List<Meta.ModelConfig.ModelInfo> tempModelInfoList = entry.getValue();
            List<Meta.ModelConfig.ModelInfo> newModelInfoList = new ArrayList<>(tempModelInfoList.stream()
                    .flatMap(modelInfo -> modelInfo.getModels().stream())
                    .collect(
                            Collectors.toMap(Meta.ModelConfig.ModelInfo::getFieldName, o -> o, (e, r) -> r)
                    ).values());

            // 使用新的 group 配置
            Meta.ModelConfig.ModelInfo newModelInfo = CollUtil.getLast(tempModelInfoList);
            newModelInfo.setModels(newModelInfoList);
            String groupKey = entry.getKey();
            groupKeyMergedModelInfoMap.put(groupKey, newModelInfo);
        }

        // 3. 将模型分组添加到结果列表
        List<Meta.ModelConfig.ModelInfo> resultList = new ArrayList<>(groupKeyMergedModelInfoMap.values());

        // 4. 将未分组的模型添加到结果列表
        List<Meta.ModelConfig.ModelInfo> noGroupModelInfoList = modelInfoList.stream().filter(modelInfo -> StrUtil.isBlank(modelInfo.getGroupKey()))
                .collect(Collectors.toList());
        resultList.addAll(new ArrayList<>(noGroupModelInfoList.stream()
                .collect(
                        Collectors.toMap(Meta.ModelConfig.ModelInfo::getFieldName, o -> o, (e, r) -> r)
                ).values()));
        return resultList;
    }


    /**
     * 制作文件模板的方法
     * 根据输入文件和模板配置生成模板文件，并返回文件配置信息
     *
     * @param templateMakerModelConfig 模板制作模型配置对象
     * @param sourceRootPath           源文件根路径
     * @param inputFile                输入文件对象
     * @return Meta.FileConfig.FileInfo 文件配置信息对象
     */
    private static Meta.FileConfig.FileInfo makeFileTemplate(TemplateMakerModelConfig templateMakerModelConfig
            , String sourceRootPath, File inputFile, TemplateMakerFileConfig.FileInfoConfig fileInfoConfig) {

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

        boolean hasTemplateFile = FileUtil.exist(fileOutputAbsolutePath); // 检查模板文件是否已存在
        if (hasTemplateFile) { // 检查模板文件是否已存在
            fileContent = FileUtil.readUtf8String(fileOutputAbsolutePath); // 读取已存在的模板文件内容
        } else { // 读取原始文件内容
            fileContent = FileUtil.readUtf8String(fileInputAbsolutePath);
        }

        // 支持多个模型，对同一个文件的内容，遍历模型进行多轮替换
        TemplateMakerModelConfig.ModelGroupConfig modelGroupConfig = templateMakerModelConfig.getModelGroupConfig();
        String newFileContent = fileContent;
        String replacement;
        for (TemplateMakerModelConfig.ModelInfoConfig modelInfoConfig : templateMakerModelConfig.getModels()) {
            // 不是分组
            if (modelGroupConfig == null) {
                replacement = String.format("${%s}", modelInfoConfig.getFieldName()); // 执行字符串替换
            } else {
                // 是分组
                String groupKey = modelGroupConfig.getGroupKey();
                // 注意挖坑要多一个层级
                replacement = String.format("${%s.%s}", groupKey, modelInfoConfig.getFieldName()); // 执行字符串替换
            }
            newFileContent = StrUtil.replace(newFileContent, modelInfoConfig.getReplaceText(), replacement);
        }

        // 文件配置信息
        // 这里是给代码生成器使用的配置信息，所以应该是ftl文件为输入路径，
        Meta.FileConfig.FileInfo fileInfo = new Meta.FileConfig.FileInfo(); // 设置输入路径
        fileInfo.setInputPath(fileOutputPath); // 设置输出路径
        fileInfo.setOutputPath(fileInputPath); // 设置文件类型
        fileInfo.setCondition(fileInfoConfig.getCondition()); // 设置过滤条件
        fileInfo.setType(FileTypeEnum.FILE.getValue()); // 设置生成类型
        fileInfo.setGenerateType(FileGenerateTypeEnum.DYNAMIC.getValue()); // 默认为动态生成

        boolean contentEquals = newFileContent.equals(fileContent); // 检查文件内容是否相等
        // 如果之前没有模板文件，且文件没有修改内容，为静态
        if (!hasTemplateFile) { // 如果之前没有模板文件，且文件没有修改内容，为静态
            if (contentEquals) { // 如果文件内容没有变化，则说明没有挖坑，则设置为静态文件
                fileInfo.setInputPath(fileInputPath);
                fileInfo.setGenerateType(FileGenerateTypeEnum.STATIC.getValue()); // 返回文件配置信息对象
            } else {
                // 输出模板文件
                FileUtil.writeUtf8String(newFileContent, fileOutputAbsolutePath);
            }
        } else if (!contentEquals) {
            FileUtil.writeUtf8String(newFileContent, fileOutputAbsolutePath);
        }
        return fileInfo;
    }

}
