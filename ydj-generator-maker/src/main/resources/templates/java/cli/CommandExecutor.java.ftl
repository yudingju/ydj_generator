package ${basePackage}.cli;

import ${basePackage}.cli.command.ConfigCommand;
import ${basePackage}.cli.command.GeneratorCommand;
import ${basePackage}.cli.command.ListCommand;
import picocli.CommandLine;

/**
 * 命令执行器类，实现了Runnable接口，用于处理和执行各种命令
 * 该类使用了picocli库来处理命令行参数和子命令
 */
@CommandLine.Command(name = "${name}", description = "${name} main command", mixinStandardHelpOptions = true)
public class CommandExecutor implements Runnable {
    // CommandLine对象，用于解析和执行命令行参数
    private final CommandLine cli;

    /**
     * 代码块，在对象构造时初始化CommandLine实例
     * 并添加了三个子命令：config、generator和list
     */ {
        cli = new CommandLine(this).addSubcommand("config", new ConfigCommand())
                .addSubcommand("generator", new GeneratorCommand())
                .addSubcommand("list", new ListCommand());

    }

    /**
     * 实现Runnable接口的run方法
     * 当没有提供子命令时，打印提示信息
     */
    @Override
    public void run() {
        System.out.println("请输入具体的命令，或输入 --help 查看帮助信息");
    }

    /**
     * 执行命令的方法
     *
     * @param args 命令行参数数组
     * @return 命令执行结果的状态码
     */
    public Integer doExecute(String[] args) {
        return cli.execute(args);
    }
}
