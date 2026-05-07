package cn.ryeme.zero.exception;

/**
 * 异常编码枚举值.
 *
 * @author Liu Jian
 */
public interface BaseExceptionCode {

    /**
     * 异常的名称. 子类枚举实现时，使用枚举的name
     *
     * @return 异常的名称.
     */
    String name();

    /**
     * 异常的编码.
     *
     * @return 错误信息编码.
     */
    int getCode();

    /**
     * 获取异常的描述信息 Message Source key, 适用于多语种.
     *
     * @return 描述信息key
     */
    String getMsgKey();

    /**
     * 异常的默认描述信息.
     *
     * @return 描述信息
     */
    String getDefaultMsg();

}