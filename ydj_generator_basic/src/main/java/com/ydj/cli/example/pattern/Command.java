package com.ydj.cli.example.pattern;

/**
 * Command接口，定义了命令模式中的命令接口
 * 命令模式是一种行为设计模式，它将请求封装为对象，从而使你可用不同的请求对客户进行参数化
 * 该接口是命令模式的核心，所有具体命令都需要实现这个接口
 *
 * @author : ydj
 * @date : 2026/12//16
 */
public interface Command {
    void execute();
}
