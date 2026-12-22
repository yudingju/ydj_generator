package com.ydj.maker.template;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.ydj.maker.meta.Meta;
import com.ydj.maker.meta.enums.FileGenerateTypeEnum;
import com.ydj.maker.meta.enums.FileTypeEnum;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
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
        String name = "acm-template-generator"; // 项目名称
        String description = "ACM 示例模板生成器"; // 项目描述

        // 1. 构造配置参数
        Meta meta = new Meta(); // 创建元数据对象
        meta.setName(name); // 设置项目名称
        meta.setDescription(description); // 设置项目描述

        // 2. 指定原始项目路径
        String projectPath = System.getProperty("user.dir"); // 获取当前工作目录
        String originProjectPath = projectPath + File.separator + "ydj_generator_demo_project/acm-template"; // 原始项目路径

        String fileInputPath = "src/com/ydj/acm/MainTemplate.java"; // 输入文件路径

        // 3. 输入模型参数信息
        Meta.ModelConfig.ModelInfo modelInfo = new Meta.ModelConfig.ModelInfo(); // 创建模型信息对象
//        modelInfo.setFieldName("outputText"); // 设置字段名
//        modelInfo.setType("String"); // 设置字段类型
//        modelInfo.setDefaultValue("sum = "); // 设置默认值

        modelInfo.setFieldName("className"); // 设置字段名
        modelInfo.setType("String"); // 设置字段类型
        modelInfo.setDefaultValue(""); // 设置默认值

//        String searchStr = "Sum: "; // 需要替换的字符串
        String searchStr = "MainTemplate"; // 需要替换的字符串
        // 复制目录并生成模板
        long id = makeTempalte(meta, originProjectPath, fileInputPath, modelInfo, searchStr, 1L);
        System.out.println("id:" + id); // 输出生成的ID
    }

    /**
     * 创建模板文件并生成配置信息
     *
     * @param meta              元数据信息，包含项目的基本配置，作为模板的基础
     * @param originProjectPath 原始项目路径，需要处理的源文件
     * @param inputFilePath     输入文件路径，包含字段配置
     * @param modelInfo         模型信息
     * @param searchStr         需要替换的字符串
     * @param id                唯一标识符，如果为null则自动生成
     * @return 返回使用的id值
     */
    public static long makeTempalte(Meta meta, String originProjectPath, String inputFilePath, Meta.ModelConfig.ModelInfo modelInfo,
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

        String fileInputPath = inputFilePath; // 输入文件路径
        String fileOutputPath = fileInputPath + ".ftl"; // 输出文件路径（模板文件）

        // 二、使用字符串替换，生成模板文件
        String fileInputAbsolutePath = sourceRootPath + File.separator + fileInputPath; // 输入文件绝对路径
        String fileOutputAbsolutePath = sourceRootPath + File.separator + fileOutputPath; // 输出文件绝对路径

        String fileContent = null; // 文件内容
        // 如果已有模板文件，则说明不是首次制作，则在模板的基础上再次挖坑
        if (FileUtil.exist(fileOutputAbsolutePath)) {
            fileContent = FileUtil.readUtf8String(fileOutputAbsolutePath); // 读取已有模板文件内容
        } else {
            fileContent = FileUtil.readUtf8String(fileInputAbsolutePath); // 读取输入文件内容
        }

        String replacement = String.format("${%s}", modelInfo.getFieldName()); // 替换字符串 // 执行字符串替换
        String newFileContent = StrUtil.replace(fileContent, searchStr, replacement);

        // 输出模板文件 // 将新内容写入模板文件
        FileUtil.writeUtf8String(newFileContent, fileOutputAbsolutePath);

        // 文件配置信息
        Meta.FileConfig.FileInfo fileInfo = new Meta.FileConfig.FileInfo(); // 设置输入路径
        fileInfo.setInputPath(fileInputPath); // 设置输出路径
        fileInfo.setOutputPath(fileOutputPath); // 设置文件类型
        fileInfo.setType(FileTypeEnum.FILE.getCode()); // 设置生成类型
        fileInfo.setGenerateType(FileGenerateTypeEnum.DYNAMIC.getCode());

        // 三、生成配置文件 // 元数据文件输出路径
        String metaOutputPath = sourceRootPath + File.separator + "meta.json";

        // 如果已有meta文件，说明不是首次制作，则在meta的基础上修改
        if (FileUtil.exist(metaOutputPath)) { // 读取已有元数据
            Meta oldMeta = JSONUtil.toBean(FileUtil.readUtf8String(metaOutputPath), Meta.class); // 复制属性
            BeanUtil.copyProperties(meta, oldMeta, CopyOptions.create().ignoreNullValue());
            meta = oldMeta;
            // 追加配置参数
            List<Meta.FileConfig.FileInfo> files = meta.getFileConfig().getFiles(); // 添加文件信息
            files.add(fileInfo);
            List<Meta.ModelConfig.ModelInfo> models = meta.getModelConfig().getModels(); // 添加模型信息
            models.add(modelInfo);

            // 配置去重 // 文件信息去重
            meta.getFileConfig().setFiles(distinctFiles(files)); // 模型信息去重
            meta.getModelConfig().setModels(distinctModels(models));

            // 首次制作，创建新的元数据配置
        } else {
            Meta.FileConfig fileConfig = new Meta.FileConfig();
            meta.setFileConfig(fileConfig); // 设置源根路径
            fileConfig.setSourceRootPath(sourceRootPath);
            List<Meta.FileConfig.FileInfo> fileInfoList = new ArrayList<>();
            fileConfig.setFiles(fileInfoList); // 添加文件信息
            fileInfoList.add(fileInfo);

            Meta.ModelConfig modelConfig = new Meta.ModelConfig();
            meta.setModelConfig(modelConfig);
            List<Meta.ModelConfig.ModelInfo> modelInfoList = new ArrayList<>();
            modelConfig.setModels(modelInfoList); // 添加模型信息
            modelInfoList.add(modelInfo);


        }
        // 2. 输出元信息文件 // 将元数据写入文件
        FileUtil.writeUtf8String(JSONUtil.toJsonPrettyStr(meta), metaOutputPath);
        // 返回使用的id值
        return id;
    }


    // 文件去重
    public static List<Meta.FileConfig.FileInfo> distinctFiles(List<Meta.FileConfig.FileInfo> files) {
        ArrayList<Meta.FileConfig.FileInfo> fileInfos = new ArrayList<>(files.stream().collect(Collectors.toMap(Meta.FileConfig.FileInfo::getInputPath, a -> a, (k1, k2) -> k2)).values());
        return fileInfos;
    }

    // 模型信息去重
    public static List<Meta.ModelConfig.ModelInfo> distinctModels(List<Meta.ModelConfig.ModelInfo> files) {
        ArrayList<Meta.ModelConfig.ModelInfo> modelInfos = new ArrayList<>(files.stream().collect(Collectors.toMap(Meta.ModelConfig.ModelInfo::getFieldName, a -> a, (k1, k2) -> k2)).values());
        return modelInfos;
    }
}
