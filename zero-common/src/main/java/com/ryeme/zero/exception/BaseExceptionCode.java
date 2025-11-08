package com.ryeme.zero.exception;

/**
 * 异常编码枚举值.
 *
 * @author Liu Jian
 */
public interface BaseExceptionCode {

    /**
     * 异常的名称. 子类枚举实现时，使用枚举的name
     * @return 异常的名称.
     */
    String name();

    /**
     * 异常的编码, 对应美杜莎的编码.
     * @return 错误信息编码.
     */
    String getCode();

    /**
     * 异常的默认描述信息.
     * @return 描述信息
     */
    String getMsg();

}