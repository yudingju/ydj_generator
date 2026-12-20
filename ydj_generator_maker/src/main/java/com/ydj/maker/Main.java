package com.ydj.maker;


import com.ydj.maker.generator.MainGenerator;
import freemarker.template.TemplateException;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        MainGenerator mainGenerator = new MainGenerator();
        try {
            mainGenerator.doGenerator();
        } catch (TemplateException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}