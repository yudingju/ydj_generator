package com.ydj.cli.example.pattern;

import lombok.Data;

/**
 * 设备类
 */
@Data  // 使用Lombok的@Data注解，自动生成getter、setter、toString等方法
public class Device {
    private String name; // 设备名称

    /**
     * 打开设备方法
     * 该方法用于打开设备，并打印出设备已打开的信息
     */
    public void open() {
        System.out.println(name + " is opened");
    }

    /**
     * 关闭设备方法
     * 该方法用于关闭设备，并打印出设备已关闭的信息
     */
    public void close() {
        System.out.println(name + " is closed");
    }

    /**
     * 播放方法
     * 该方法用于使设备开始播放，并打印出设备正在播放的信息
     */
    public void play() {
        System.out.println(name + " is playing");
    }

    /**
     * 暂停方法
     * 该方法用于暂停某个对象的操作，并打印出暂停信息
     */
    public void pause() {
        // 打印对象名称和暂停状态信息
        System.out.println(name + " is paused");
    }

    /**
     * 停止方法
     * 该方法用于执行停止操作，目前为空实现
     */
    public void stop() {
        // 方法体为空，可能需要在子类中重写此方法以实现具体的停止逻辑
        System.out.println(name + " is stopped");
    }
}
