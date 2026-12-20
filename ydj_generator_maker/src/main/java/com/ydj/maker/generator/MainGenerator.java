package com.ydj.maker.generator;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.resource.ClassPathResource;
import cn.hutool.core.util.StrUtil;
import com.ydj.maker.generator.file.DynamicFileGenerator;
import com.ydj.maker.generator.file.StaticFileGenerator;
import com.ydj.maker.meta.Meta;
import com.ydj.maker.meta.MetaManager;

import java.io.File;

public class MainGenerator extends MainTemplateGenerator{

    @Override
    protected void buildDist(String outputBasePath, String sourceOutputPath, String jarPath, String shellOutputFilePath) {
        System.out.println("不需要精简版");
    }

}
