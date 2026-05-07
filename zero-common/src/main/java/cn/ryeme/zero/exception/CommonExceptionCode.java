package cn.ryeme.zero.exception;

import lombok.Getter;

/**
 * 公共的服务异常.
 *
 * @author Liu Jian
 */
@Getter
public enum CommonExceptionCode implements BaseExceptionCode {

    /**
     * 没有权限
     */
    E4000000_NO_PRIVILEGE(400000, "", "无权限"),

    // 参数异常
    /**
     * 参数不可以为空
     */
    E400001_ARGS_NULL(400001,  "", "参数不可以为空"),

    /**
     * 指定的参数不可以为空
     */
    E400002_ARGS_BLANK(400002, "", "参数[{0}]不可以为空"),

    /**
     * 指定的参数不可以为空
     */
    E400003_ILLEGAL_ARGS_RANGE(400003, "", "参数[{0}]取值不正确，取值区间为[{1}-{2}]"),

    /**
     * 参数校验失败
     */
    E400004_ARGS_VALIDATE_FAILED(400004, "", "参数校验失败,详细:[{0}]"),

    /**
     * 请求方法不支持
     */
    E400005_ILLEGAL_REQUEST_METHOD(400005, "", "请求方法[{0}]不支持，可使用[{1}]方法"),

    /**
     * 传入的值不是数值型
     */
    E400006_NOT_NUMBER(400006, "", "[{0}]的值[{1}]不是数值型"),

    /**
     * 参数异常，输出提示的信息
     */
    E400007_ILLEGAL_ARGS(400007, "", "{0}"),

    /**
     * 编码异常
     */
    E400008_ENCODE_ERROR(400008, "", "编码异常"),

    /**
     * 编码异常
     */
    E400009_DECODE_ERROR(400009, "", "解码异常"),

    /**
     * 当前用户未登录
     */
    E400010_NOT_LOGIN(400010, "", "用户未登录"),

    /**
     * TOKEN 无效.
     */
    E400011_INVALID_TOKEN(400011, "", "无效的 Token"),

    /**
     * 访问数据库异常
     */
    E400012_ILLEGAL_ACCESS(400012, "", "数据访问异常"),

    /**
     * TOKEN 已过期.
     */
    E400013_EXPIRED_TOKEN(400013, "", "Token 已过期"),

    /**
     * 认证失败
     */
    E400014_FAILED_AUTH_TOKEN(400014, "", "Token 认证失败"),

    // 用户认证错误 --------------------------------------------------
    /**
     * 用户被禁用
     */
    E400015_ACCOUNT_BLOCK(400015, "", "用户已被禁用"),

    /**
     * 用户的账号密码不正确
     */
    E400016_ACCOUNT_PASSWORD_ERROR(400016, "", "账号密码错误"),

    // 服务端异常
    /**
     * 系统级异常
     */
    E500000_UNEXPECT_EXCEPTION(500000, "", "系统异常"),

    /**
     * 对应的类不存在
     */
    E500001_CLASS_INSTANCE(500001, "", "系统异常，类[{0}]实例化失败"),

    /**
     * 指定的类，未找到方法
     */
    E500002_METHOD_NOT_FOUND(500002, "", "系统异常，类[{0}]找不到方法[{1}]"),

    /**
     * 系统初始化异常
     */
    E500003_SYS_INIT(500003, "", "{0}"),

    /**
     * 未知异常，没有归类的异常
     */
    E500004_UNEXPECTED_ERROR(500004, "", "{0}"),

    /**
     * 未知异常，没有归类的异常
     */
    E500005_NOT_FOUND_BEAN(500005, "", "找不到Bean类{0}"),

    ;

    /**
     * 异常的编码.
     */
    private final int code;

    /**
     * 描述信息对应的key, 用于多语言.
     */
    private final String msgKey;

    /**
     * 异常的默认描述信息.
     */
    private final String defaultMsg;

    CommonExceptionCode(int code, String msgKey, String defaultMsg) {
        this.code = code;
        this.msgKey = msgKey;
        this.defaultMsg = defaultMsg;
    }

}