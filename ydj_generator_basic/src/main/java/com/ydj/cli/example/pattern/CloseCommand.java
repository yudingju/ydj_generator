package com.ydj.cli.example.pattern;

/**
 * CloseCommand类实现了Command接口，用于封装关闭设备的操作
 * 这是一个命令模式的具体命令类，它持有一个Device对象的引用
 */
public class CloseCommand implements Command {
    // 设备对象，将被执行关闭操作
    Device device;

    /**
     * 构造函数，初始化CloseCommand
     *
     * @param device 需要被关闭的设备对象
     */
    public CloseCommand(Device device) {
        this.device = device;
    }

    /**
     * 实现Command接口的execute方法，执行关闭设备的操作
     */
    @Override
    public void execute() {
        device.close();
    }
}
