package com.ryeme.zero.exception;

import lombok.Getter;

import java.io.Serial;
import java.text.MessageFormat;
import java.util.Arrays;

/**
 * 应用异常.
 *
 * @author Liu Jian at 2024/8/6 18:00
 */
@Getter
public class AppException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 8933996674689263186L;

    /**
     * 错误编码.
     */
    private final BaseExceptionCode errCode;

    /**
     * 异常的描述信息.
     */
    private Object[] args;

    public AppException(BaseExceptionCode errCode) {
        super();
        this.errCode = errCode;
    }

    public AppException(BaseExceptionCode errCode, Object... args) {
        this(errCode);
        this.args = args;
    }

    public AppException(Throwable throwable, BaseExceptionCode errCode, Object... args) {
        super(throwable);
        this.errCode = errCode;
        this.args = args;
    }

    public AppException(String marker, Object... args) {
        this(CommonExceptionCode.E400007_ILLEGAL_ARGS);
        this.args = new String[] { new MessageFormat(marker).format(args) };
    }

    public AppException(Throwable throwable, String marker, Object... args) {
        super(throwable);
        this.errCode = CommonExceptionCode.E400007_ILLEGAL_ARGS;
        this.args = new String[] { new MessageFormat(marker).format(args) };
    }

    /**
     * @see Object#toString()
     */
    @Override
    public String toString() {
        return "AppException{" +
                "errCode=" + errCode.getCode() +
                ", errMsg=" + errCode.getMsg() +
                ", args=" + Arrays.toString(args) +
                '}';
    }

}
