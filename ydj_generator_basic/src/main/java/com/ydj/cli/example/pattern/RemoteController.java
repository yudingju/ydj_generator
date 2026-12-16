package com.ydj.cli.example.pattern;

/**
 * 遥控器类，用于执行各种命令
 * 这是一个命令模式(Command Pattern)的实现，将请求封装为对象，从而使你可用不同的请求对客户进行参数化
 */
public class RemoteController {

    // 定义各种命令对象
    private OpenCommand openCommand;      // 打开命令
    private CloseCommand closeCommand;    // 关闭命令
    private PauseCommand pauseCommand;    // 暂停命令
    private PlayCommand playCommand;      // 播放命令
    private StopCommand stopCommand;      // 停止命令

    /**
     * 构造函数，初始化所有命令
     *
     * @param openCommand  打开命令对象
     * @param closeCommand 关闭命令对象
     * @param pauseCommand 暂停命令对象
     * @param playCommand  播放命令对象
     * @param stopCommand  停止命令对象
     */
    public RemoteController(OpenCommand openCommand, CloseCommand closeCommand, PauseCommand pauseCommand, PlayCommand playCommand, StopCommand stopCommand) {
        this.openCommand = openCommand;
        this.closeCommand = closeCommand;
        this.pauseCommand = pauseCommand;
        this.playCommand = playCommand;
        this.stopCommand = stopCommand;
    }

    /**
     * 执行打开操作
     */

    public void open() {
        openCommand.execute();
    }

    /**
     * 执行关闭操作
     */

    public void close() {
        closeCommand.execute();
    }

    /**
     * 执行暂停操作
     */

    public void pause() {
        pauseCommand.execute();
    }

    /**
     * 执行播放操作
     */

    public void play() {
        playCommand.execute();
    }

    /**
     * 执行停止操作
     */

    public void stop() {
        stopCommand.execute();
    }
}
