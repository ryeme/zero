package cn.ryeme.zero.exception;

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
    private final Object[] args;

    public AppException(BaseExceptionCode errCode, Object... args) {
        super();
        this.errCode = errCode;
        this.args = args;
    }

    public AppException(Throwable throwable, BaseExceptionCode errCode, Object... args) {
        super(throwable);
        this.errCode = errCode;
        this.args = args;
    }

    /**
     * 获取错误编码.
     *
     * @return 错误编码.
     */
    public int getCode() {
        return errCode.getCode();
    }

    /**
     * 获取错误信息.
     *
     * @return 错误信息.
     */
    @Override
    public String getMessage() {
        String raw = errCode.getDefaultMsg();
        return (args == null || args.length == 0) ? raw : new MessageFormat(raw).format(args);
    }

    /**
     * @see RuntimeException#toString()
     */
    @Override
    public String toString() {
        return "AppException{" +
                "errCode=" + errCode.getCode() +
                ", errMsg=" + errCode.getDefaultMsg() +
                ", args=" + Arrays.toString(args) +
                '}';
    }

}
