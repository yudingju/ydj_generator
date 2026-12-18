package com.ydj.maker;

import com.ydj.cli.CommandExecutor;


public class Main {
    public static void main(String[] args) {
        CommandExecutor executor = new CommandExecutor();
        executor.doExecute(args);
    }
}