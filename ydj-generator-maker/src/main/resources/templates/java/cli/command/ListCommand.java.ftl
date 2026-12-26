package ${basePackage}.cli.command;

import cn.hutool.core.io.FileUtil;
import picocli.CommandLine;

import java.io.File;
import java.util.List;

@CommandLine.Command(name = "list", description = "查看文件列表", mixinStandardHelpOptions = true)
// 注解：定义命令行命令，命令名为"list"，描述为"查看文件列表"，并包含标准帮助选项
public class ListCommand implements Runnable { // 类声明：实现Runnable接口，表示可执行命令

    @Override // 注解：表示重写父类方法
    public void run() { // 实现Runnable接口的run方法，命令执行入口
        // 输入路径
        String absolutePath = new File("${fileConfig.inputRootPath}").getAbsolutePath();
        List<File> files = FileUtil.loopFiles(absolutePath); // 获取指定路径下的所有文件列表
        files.forEach(file -> System.out.println(file.getName())); // 遍历并打印所有文件名
    }
}