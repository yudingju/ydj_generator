package com.ydj.cli.example.pattern;

public class RemoteController {
    private OpenCommand openCommand;
    private CloseCommand closeCommand;
    private PauseCommand pauseCommand;
    private PlayCommand playCommand;
    private StopCommand stopCommand;

    public RemoteController(OpenCommand openCommand, CloseCommand closeCommand, PauseCommand pauseCommand, PlayCommand playCommand, StopCommand stopCommand) {
        this.openCommand = openCommand;
        this.closeCommand = closeCommand;
        this.pauseCommand = pauseCommand;
        this.playCommand = playCommand;
        this.stopCommand = stopCommand;
    }


    public void open() {
        openCommand.execute();
    }

    public void close() {
        closeCommand.execute();
    }

    public void pause() {
        pauseCommand.execute();
    }

    public void play() {
        playCommand.execute();
    }

    public void stop() {
        stopCommand.execute();
    }


    public static void main(String[] args) {
//        Device device = new Device();
//        device.setName("tv");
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
