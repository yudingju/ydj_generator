package com.ydj.cli.example;

import picocli.CommandLine;
import picocli.CommandLine.Option;

import java.util.concurrent.Callable;

@CommandLine.Command(name = "login", description = "Login to the system", mixinStandardHelpOptions = true)
public class Login implements Callable<Integer> {
    @Option(names = {"-u", "--user"}, description = "User name",required = true)
    String user;

    @Option(names = {"-p", "--password"}, required = true, arity = "0..1", description = "Passphrase", interactive = true, echo = true, prompt = "请输入密码：")
    String password;

    @Option(names = {"-cp", "--checkedPassword"}, required = true, arity = "0..1", description = "checked Password", interactive = true, echo = true, prompt = "请输入确认密码：")
    String checkedPassword;

    public Integer call() throws Exception {
        if (!password.equals(checkedPassword)) {
            return -1;
        }
        if (!"123".equals(password)) {
            return -1;
        }
        return 0;
    }

    public static void main(String[] args) {

        while ((new CommandLine(new Login()).execute("-u", "user123", "-p", "-cp")) != 0) {
            System.out.println("password is error or password is not equal checkedPassword");
        }
        System.out.println("login success");

    }
}
