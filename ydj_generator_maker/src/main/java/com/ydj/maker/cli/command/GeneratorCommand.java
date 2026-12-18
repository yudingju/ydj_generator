package com.ydj.maker.cli.command;

import cn.hutool.core.bean.BeanUtil;
import com.ydj.maker.generator.file.FileGenerator;
import com.ydj.maker.generator.model.DataModel;
import freemarker.template.TemplateException;
import lombok.Data;
import picocli.CommandLine;

import java.io.IOException;

@CommandLine.Command(name = "generator", description = "生成代码", mixinStandardHelpOptions = true)
@Data
public class GeneratorCommand implements Runnable {
    /**
     * 是否生成循环
     */
    @CommandLine.Option(names = {"-l", "--loop"}, arity = "0..1", description = "循环", interactive = true, echo = true)
    private boolean loop;

    /**
     * 作者注释
     */
    @CommandLine.Option(names = {"-a", "--author"}, arity = "0..1", description = "作者", interactive = true, echo = true)
    private String author = "ydj";

    /**
     * 输出信息
     */
    @CommandLine.Option(names = {"-o", "--outputText"}, arity = "0..1", description = "输出内容", interactive = true, echo = true)
    private String outputText = "Sum = ";

    @Override
    public void run() {
        DataModel dataModel = new DataModel();
        BeanUtil.copyProperties(this, dataModel);
        System.out.println("配置信息：" + dataModel);
        try {
            FileGenerator.doGenerate(dataModel);
        } catch (IOException | TemplateException e) {
            throw new RuntimeException(e);
        }

    }
}
