package com.ydj.maker.generator;

import com.ydj.maker.meta.Meta;
import com.ydj.maker.meta.MetaManager;

public class MainGenerator {

    public static void main(String[] args) {
        Meta metaObject = MetaManager.getMetaObject();
        System.out.println(metaObject);
    }
}
