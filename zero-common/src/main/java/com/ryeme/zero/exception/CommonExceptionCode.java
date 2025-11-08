package com.ryeme.zero.exception;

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
    E4000000_NO_PRIVILEGE("E4000000", "无权限"),

    // 参数异常
    /** 参数不可以为空 */
    E400001_ARGS_NULL("E400001", "参数不可以为空"),

    /** 指定的参数不可以为空 */
    E400002_ARGS_BLANK("E400002", "参数[{0}]不可以为空"),

    /** 指定的参数不可以为空 */
    E400003_ILLEGAL_ARGS_RANGE("E400003", "参数[{0}]取值不正确，取值区间为[{1}-{2}]"),

    /** 参数校验失败 */
    E400004_ARGS_VALIDATE_FAILED("E400004", "参数校验失败,详细:[{0}]"),

    /** 请求方法不支持 */
    E400005_ILLEGAL_REQUEST_METHOD("E400005", "请求方法[{0}]不支持，可使用[{1}]方法"),

    /** 传入的值不是数值型 */
    E400006_NOT_NUMBER("400006", "[{0}]的值[{1}]不是数值型"),

    /** 参数异常，输出提示的信息 */
    E400007_ILLEGAL_ARGS("400007", "{0}"),

    /** 编码异常 */
    E400008_ENCODE_ERROR("E400008", "编码异常"),

    /** 编码异常 */
    E400009_DECODE_ERROR("E400009", "解码异常"),

    /** 当前用户未登录 */
    E400010_NOT_LOGIN("E400010", "用户未登录"),

    /** TOKEN 无效. */
    E400011_INVALID_TOKEN("E400011", "无效的 Token"),

    /** TOKEN 已过期. */
    E400013_EXPIRED_TOKEN("E400013", "Token 已过期"),

    /** 认证失败 */
    E400014_FAILED_AUTH_TOKEN("E400014", "Token 认证失败"),

    /** 访问数据库异常 */
    E400012_ILLEGAL_ACCESS("E400012", "数据访问异常"),

    // 用户认证错误 --------------------------------------------------
    /** 用户被禁用 */
    E400015_ACCOUNT_BLOCK("E400015", "用户已被禁用"),

    /** 用户的额账号的密码不正确 */
    E400016_ACCOUNT_PASSWORD_ERROR("E400016", "账号密码错误"),

    // 服务端异常
    /** 未知的异常时 */
    E500000_UNEXPECT_EXCEPTION("E500000", "系统异常"),

    /** 对应的类不存在 */
    E500001_CLASS_INSTANCE("E500001", "系统异常，类[{0}]实例化失败"),

    /** 指定的类，未找到方法 */
    E500002_METHOD_NOT_FOUND("E500002", "系统异常，类[{0}]找不到方法[{1}]"),

    /** 系统初始化异常 */
    E500003_SYS_INIT("E500003", "{0}"),

    /** 未知异常，没有归类的异常 */
    E500004_UNEXPECTED_ERROR("E500004", "{0}"),

    /** 未知异常，没有归类的异常 */
    E500005_NOT_FOUND_BEAN("E500005", "找不到Bean类{0}"),

    /** 请求微信报错 */
    E500006_WECHAT("E500006", "{0}"),
    ;

    /**
     * 异常的编码, 对应美杜莎的编码.
     */
    private final String code;

    /**
     * 异常的默认描述信息.
     */
    private final String msg;

    CommonExceptionCode(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }

}