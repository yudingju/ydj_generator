package com.ydj.cli.example.pattern;

/**
 * Client类是程序的入口点，用于演示命令模式的使用
 */
public class Client {
    /**
     * 程序的主方法，创建设备对象和远程控制器对象，并调用各种命令
     *
     * @param args 命令行参数（未使用）
     */
    public static void main(String[] args) {
        // 创建Device对象并设置名称为"music"
        // 注释掉的代码是另一种可能的设备初始化方式（名称为"tv"）
//        Device device = new Device();
//        device.setName("tv");
        // 创建Device对象并设置名称为"music"
        Device device = new Device();
        device.setName("music");

        RemoteController remoteController = new RemoteController(new OpenCommand(device), new CloseCommand(device), new PauseCommand(device), new PlayCommand(device), new StopCommand(device));
        remoteController.open();
        remoteController.close();
        remoteController.pause();
        remoteController.play();
        remoteController.stop();
    }
}
