package com.ydj.maker.meta;

import cn.hutool.core.io.resource.ResourceUtil;
import cn.hutool.json.JSONUtil;

/**
 * MetaManager类，用于管理Meta对象的单例实例
 * 采用双重检查锁定(Double-Checked Locking)模式确保线程安全
 *
 * @author : ydj
 * @date : 2026/12/18
 */
public class MetaManager {
    // 使用volatile关键字确保多线程环境下变量的可见性，防止指令重排序
    private static volatile Meta meta;

    /**
     * 私有的构造函数
     * 这表明该类采用了单例模式，通过私有构造函数防止外部代码直接创建新的实例
     */
    private MetaManager() {

    }

    /**
     * 获取Meta对象的静态方法，采用双重检查锁定模式实现线程安全的单例模式
     *
     * @return 返回Meta对象实例
     */
    public static Meta getMetaObject() {
        // 首次检查，如果meta不为null则直接返回，避免不必要的同步
        if (meta == null) {
            // 同步代码块，确保只有一个线程能进入初始化过程
            synchronized (MetaManager.class) {
                // 第二次检查，防止多个线程同时通过第一次检查后重复创建实例
                if (meta == null) {
                    // 初始化Meta对象
                    meta = initMeta();
                }
            }
        }
        // 返回已初始化的Meta对象实例
        return meta;
    }

    /**
     * 初始化元数据方法
     * 从配置文件中读取元数据并转换为Meta对象
     *
     * @return 返回初始化后的Meta对象
     */
    private static Meta initMeta() {
        // 读取meta.json配置文件内容为字符串
//        String metaJson = ResourceUtil.readUtf8Str("meta.json");
        String metaJson = ResourceUtil.readUtf8Str("springboot-init-meta.json");
        // 将JSON字符串转换为Meta对象
        Meta meta = JSONUtil.toBean(metaJson, Meta.class);
        // 校验必输项和填充默认值
        MetaValidator.validateAndFill(meta);

        return meta;
    }


}
