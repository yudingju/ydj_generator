package com.ydj;

import com.ydj.cli.CommandExecutor;


public class Main {
    public static void main(String[] args) {
        CommandExecutor executor = new CommandExecutor();
//        args = new String[]{"--help"};
//        args = new String[]{"config"};

//        args = new String[]{"list","--help"};
//        args = new String[]{"generator","--help"};
        args = new String[]{"generator","-l","-a","-o"};
        executor.doExecute(args);
    }
}