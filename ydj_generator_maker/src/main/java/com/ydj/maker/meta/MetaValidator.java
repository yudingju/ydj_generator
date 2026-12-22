package com.ydj.maker.meta;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.ydj.maker.meta.enums.FileTypeEnum;
import com.ydj.maker.meta.enums.FileGenerateTypeEnum;
import com.ydj.maker.meta.enums.ModelTypeEnum;

import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class MetaValidator {

    /**
     * 验证并填充元数据的各个配置部分
     * 该方法作为入口点，依次调用其他方法验证和填充元数据的基本信息、文件配置和模型配置
     *
     * @param meta 需要验证和填充的元数据对象
     */
    public static void validateAndFill(Meta meta) {

        // 验证并填充元数据的基本信息部分
        validateAndFillMetaBasicInfo(meta);

        // 验证并填充文件配置信息部分
        validateAndFillFileConfig(meta);

        // 验证并填充模型配置信息部分
        validateAndFillModelConfig(meta);


    }

    /**
     * 验证并填充模型配置信息
     * 该方法检查模型配置对象是否为空，以及模型列表是否为空
     * 如果模型配置存在，则遍历模型信息列表，验证文件名是否为空
     * 如果类型为空，则默认设置为"String"
     *
     * @param meta 包含模型配置的元数据对象
     * @throws MetaException 当模型配置中的文件名为空时抛出异常
     */
    private static void validateAndFillModelConfig(Meta meta) {
        // 获取模型配置对象，用于后续验证和填充
        Meta.ModelConfig modelConfig = meta.getModelConfig();
        // 如果模型配置为空，直接返回
        if (modelConfig == null) {
            return;
        }
        // 如果模型列表为空，直接返回
        if (CollectionUtil.isEmpty(modelConfig.getModels())) {
            return;
        }
        // 遍历模型信息列表
        for (Meta.ModelConfig.ModelInfo modelInfo : modelConfig.getModels()) {
            validateModelsByGroup(modelInfo);
        }
    }

    /**
     * 根据分组验证模型配置信息
     * 该方法采用递归方式，处理分组模型和单个模型的验证
     *
     * @param modelInfo 模型配置信息对象，包含模型或模型分组的配置
     */
    private static void validateModelsByGroup(Meta.ModelConfig.ModelInfo modelInfo) {
        // 获取模型分组的键值，用于判断是否为分组
        String groupKey = modelInfo.getGroupKey();
        // 判断分组键是否存在，如果存在则表示这是一个模型分组
        if (StrUtil.isNotBlank(groupKey)) { // 是分组,则取分组下的models进行校验
            // 获取分组下的所有模型列表
            List<Meta.ModelConfig.ModelInfo> models = modelInfo.getModels();
            // 如果模型列表为空，直接返回
            if (CollectionUtil.isEmpty(models)) {
                return;
            }
            // 生成中间参数，将每个模型的字段名转换为"--字段名"的格式，并用逗号连接
            String allArgsStr = models.stream()
                    .map(subModelInfo -> String.format("\"--%s\"", subModelInfo.getFieldName()))
                    .collect(Collectors.joining(", "));
            // 将生成的参数字符串设置回模型信息对象
            modelInfo.setAllArgsStr(allArgsStr);

            // 遍历分组中的每个模型，递归调用验证方法，确保每个子模型都得到验证
            for (Meta.ModelConfig.ModelInfo model : models) {
                validateModelsByGroup(model);
            }
        } else {
            // 如果不是分组，则直接验证单个模型信息
            validateModelInfo(modelInfo);
        }
    }

    /**
     * 验证模型信息的方法
     *
     * @param modelInfo 需要验证的模型信息对象
     * @throws MetaException 当模型信息不符合要求时抛出异常
     */
    private static void validateModelInfo(Meta.ModelConfig.ModelInfo modelInfo) {
        // 获取文件名
        String fieldName = modelInfo.getFieldName();
        // 检查文件名是否为空，为空则抛出异常
        if (StrUtil.isBlank(fieldName)) {
            throw new MetaException("modelConfig.model.fieldName不能为空");
        }
        // 获取模型类型
        String type = modelInfo.getType();
        // 如果类型为空，则设置为默认值"String"
        if (StrUtil.isBlank(type)) {
            modelInfo.setType(ModelTypeEnum.STRING.getCode());
        }
    }

    /**
     * 验证并填充文件配置信息
     *
     * @param meta 包含文件配置的元数据对象
     * @throws MetaException 当必要配置缺失时抛出异常
     */
    private static void validateAndFillFileConfig(Meta meta) {
        // 获取文件配置对象
        Meta.FileConfig fileConfig = meta.getFileConfig();
        // 检查文件配置是否为空
        if (fileConfig == null) {
            throw new MetaException("fileConfig不能为空");
        }
        // 获取源根路径
        String sourceRootPath = fileConfig.getSourceRootPath();
        // 检查源根路径是否为空
        if (StrUtil.isBlank(sourceRootPath)) {
            throw new MetaException("fileConfig.sourceRootPath不能为空");
        }

        // 获取输入根路径
        String inputRootPath = fileConfig.getInputRootPath();
        // 构建默认源路径
        String defaultSourcePath = ".source/" + FileUtil.getLastPathEle(Paths.get(sourceRootPath)).getFileName().toString();
        // 如果输入根路径为空，则设置为默认源路径
        if (StrUtil.isBlank(inputRootPath)) {
            fileConfig.setInputRootPath(defaultSourcePath);
        }

        // 设置输出路径，如果为空则使用默认值"generated"
        String outputPath = StrUtil.blankToDefault(fileConfig.getOutputPath(), "generated");
        fileConfig.setOutputPath(outputPath);

        // 设置文件类型，如果为空则使用默认值"dir"
        String type = StrUtil.blankToDefault(fileConfig.getType(), FileTypeEnum.DIR.getCode());
        fileConfig.setType(type);

        // 如果文件列表为空，则直接返回
        if (CollectionUtil.isEmpty(fileConfig.getFiles())) {
            return;
        }
        // 遍历处理每个文件配置信息
        for (Meta.FileConfig.FileInfo fileInfo : fileConfig.getFiles()) {
            // 处理文件类型
            validateFileInfoByGroup(fileInfo);
        }
    }

    private static void validateFileInfoByGroup(Meta.FileConfig.FileInfo fileInfo) {
        String fileInfoType = fileInfo.getType(); // 获取文件类型
        if (FileTypeEnum.GROUP.getCode().equals(fileInfoType)) { // 如果是分组，则递归处理子文件
            List<Meta.FileConfig.FileInfo> files = fileInfo.getFiles();
            if (CollectionUtil.isEmpty(files)) {
                return;
            }
            for (Meta.FileConfig.FileInfo subFileInfo : files) {
                validateFileInfoByGroup(subFileInfo);
            }
        } else {
            validateFileInfo(fileInfo);
        }
    }

    private static void validateFileInfo(Meta.FileConfig.FileInfo fileInfo) {
        // 获取输入路径
        String inputPath = fileInfo.getInputPath();
        // 检查输入路径是否为空
        if (StrUtil.isBlank(inputPath)) {
            throw new MetaException("fileConfig.files.inputPath不能为空");
        }

        // 处理文件输出路径
        String fileInfoOutputPath = fileInfo.getOutputPath();
        if (StrUtil.isBlank(fileInfoOutputPath)) {
            // 如果是ftl文件，去掉.ftl后缀作为输出路径
            if (inputPath.endsWith(".ftl")) {
                fileInfoOutputPath = inputPath.substring(0, inputPath.lastIndexOf(".ftl"));
            } else {
                fileInfoOutputPath = inputPath;
            }
            fileInfo.setOutputPath(fileInfoOutputPath);
        }

        String fileInfoType = fileInfo.getType();
        if (StrUtil.isBlank(fileInfoType)) {
            // 如果输入路径没有后缀，则设置为文件类型，否则设置为目录类型
            if (StrUtil.isBlank(FileUtil.getSuffix(inputPath))) {
                fileInfo.setType(FileTypeEnum.FILE.getCode());
            } else {
                fileInfo.setType(FileTypeEnum.DIR.getCode());
            }
        }
        // 处理生成类型
        String generateType = fileInfo.getGenerateType();
        if (StrUtil.isBlank(generateType)) {
            // 如果是ftl文件，设置为动态生成，否则设置为静态生成
            if (inputPath.endsWith(".ftl")) {
                fileInfo.setGenerateType(FileGenerateTypeEnum.DYNAMIC.getCode());
            } else {
                fileInfo.setGenerateType(FileGenerateTypeEnum.STATIC.getCode());
            }
        }
    }

    /**
     * 验证并填充Meta的基本信息
     * 如果Meta对象中的某些字段为空，则使用默认值进行填充
     *
     * @param meta 需要验证和填充的Meta对象
     */
    private static void validateAndFillMetaBasicInfo(Meta meta) {
        // 设置名称，如果为空则使用默认值"ydj_generator_maker"
        String name = StrUtil.blankToDefault(meta.getName(), "ydj_generator_maker");
        meta.setName(name);

        // 设置描述，如果为空则使用默认值"这是一个制作ACM模板的代码生成器"
        String description = StrUtil.blankToDefault(meta.getDescription(), "这是一个制作ACM模板的代码生成器");
        meta.setDescription(description);

        // 设置基础包名，如果为空则使用默认值"com.ydjStudy"
        String basePackage = StrUtil.blankToDefault(meta.getBasePackage(), "com.ydjStudy");
        meta.setBasePackage(basePackage);

        // 设置版本号，如果为空则使用默认值"1.0.0"
        String version = StrUtil.blankToDefault(meta.getVersion(), "1.0.0");
        meta.setVersion(version);

        // 设置作者，如果为空则使用默认值"ydj"
        String author = StrUtil.blankToDefault(meta.getAuthor(), "ydj");
        meta.setAuthor(author);

        // 设置创建时间，如果为空则使用当前时间
        String createTime = StrUtil.blankToDefault(meta.getCreateTime(), DateUtil.now());
        meta.setCreateTime(createTime);
    }
}
