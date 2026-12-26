package com.ydj.cli.example;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

@Command(name = "ASCIIArt", version = "ASCIIArt 1.0", mixinStandardHelpOptions = true)
public class ASCIIArt implements Runnable {

    @Option(names = {"-s", "--font-size"}, description = "Font size")
    int fontSize = 19;

    @Parameters(paramLabel = "<word>", defaultValue = "Hello, picocli",
            description = "Words to be translated into ASCII art.")
    private String[] words = {"Hello,", "picocli"};

    @Override
    public void run() {
        // 自己实现业务逻辑
        System.out.println("fontSize = " + fontSize);
        System.out.println("words = " + String.join(",", words));
    }

/**
 * 程序的主入口方法
 * @param args 命令行参数数组
 */
    public static void main(String[] args) {
    // 创建CommandLine实例，传入ASCIIArt对象，并执行命令行参数
    // execute方法返回退出码，用于表示程序执行状态
        int exitCode = new CommandLine(new ASCIIArt()).execute(args);
    // 根据执行结果设置系统退出码
    // 0表示正常退出，非0表示异常退出或其他状态
        System.exit(exitCode);
    }
}
