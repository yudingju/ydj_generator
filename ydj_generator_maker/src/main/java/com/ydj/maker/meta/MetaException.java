package com.ydj.maker.meta;

/**
 * 自定义异常类
 * 继承自RuntimeException，属于运行时异常
 */
public class MetaException extends RuntimeException {

    /**
     * 构造函数，接受一个字符串参数作为异常信息
     *
     * @param message 异常的详细描述信息
     */
    public MetaException(String message) {
        super(message);
    }

    /**
     * 构造函数，接受两个参数：异常信息和原因
     *
     * @param message 异常的详细描述信息
     * @param cause   导致此异常发生的原始异常原因
     */
    public MetaException(String message, Throwable cause) {
        super(message, cause);
    }
}
