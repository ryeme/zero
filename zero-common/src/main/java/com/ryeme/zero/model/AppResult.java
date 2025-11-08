package com.ryeme.zero.model;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * HTTP/RPC 等接口的返回结果, 包装类.
 *
 * @author Liu Jian at 2024/8/6 14:33
 */
@Data
public class AppResult<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 2929187934584232641L;

    /**
     * 成功返回的状态码.
     */
    private static final String SUCCESS_CODE = "200";

    /**
     * 成功返回的消息.
     */
    private static final String SUCCESS_MSG = "";

    /**
     * 状态码.
     */
    private String code;

    /**
     * 消息
     */
    private String msg;

    /**
     * 请求的数据.
     */
    private T data;

    /**
     * 服务器时间，对象创建的时间.
     */
    private Date dt;

    public AppResult() {
        dt = new Date();
    }

    public AppResult(T data) {
        this(SUCCESS_CODE, SUCCESS_MSG, data);
    }

    public AppResult(String code, String msg, T data) {
        this();
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    /**
     * 请求是否成功.
     *
     * @return true 如果请求成功，否则返回 false.
     */
    public boolean isSuccess() {
        return SUCCESS_CODE.equals(code);
    }

    /**
     * 创建一个成功的返回对象.
     * @param data 返回数据.
     * @return ApiResponse 结果包装.
     * @param <T> 返回数据类型.
     */
    public static <T> AppResult<T> success(T data) {
        return new AppResult<T>(data);
    }

    /**
     * 创建一个失败的返回对象.
     * @param errCode 错误码.
     * @param errMsg 错误消息.
     * @return ApiResponse 结果包装.
     * @param <T> 返回数据类型.
     */
    public static <T> AppResult<T> fail(String errCode, String errMsg) {
        return new AppResult<>(errCode, errMsg, null);
    }

}
