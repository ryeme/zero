package cn.ryeme.zero.model;

/**
 * 枚举类的基类. Enum 类型继承该类，该值中的 code 会通过 mybatis type handler 持久化到数据库中.
 *
 * @author River Liu
 * @version v1 2025/8/29 17:00
 */
public interface BaseEnum {

    /**
     * 获取枚举值
     *
     * @return 枚举值
     */
    int getCode();
}
