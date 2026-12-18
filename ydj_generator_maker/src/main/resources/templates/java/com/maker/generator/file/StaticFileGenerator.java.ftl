package ${basePackage}.generator.file;

import cn.hutool.core.io.FileUtil;

public class StaticFileGenerator {

    /**
     * 使用Hutool工具类进行文件复制的方法
     *
     * @param inputPath 源文件路径
     * @param descPath  目标文件路径
     */
    public static void copyByHutool(String inputPath, String descPath) {
        // 使用FileUtil.copy方法复制文件
        // 第三个参数true表示如果目标文件存在则覆盖
        FileUtil.copy(inputPath, descPath, true);
    }
}
