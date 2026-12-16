package com.ydj.cli.example.pattern;

/**
 * PauseCommand类实现了Command接口，是一个打开设备的命令类
 * 它封装了Device对象，并提供了执行打开设备操作的方法
 */
public class PauseCommand implements Command {
    // Device类型的成员变量，用于存储要操作的设备对象
    Device device;

    /**
     * 构造函数，接收一个Device对象作为参数
     *
     * @param device 要操作的设备对象
     */
    public PauseCommand(Device device) {
        this.device = device;
    }

    /**
     * 实现Command接口的execute方法，调用设备的pause方法
     * 执行打开设备的操作
     */
    @Override
    public void execute() {
        device.pause();
    }
}
