package cn.ryeme.zero.param;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 分页查询参数.
 *
 * @author Liu Jian
 * @version v1 2024/9/12 20:40
 */
@Data
public class PageQueryParam implements Serializable {

    @Serial
    private static final long serialVersionUID = -859884989158215343L;

    /**
     * 分页页码.
     */
    @Min(1)
    private int pageNum = 1;

    /**
     * 分页大小.
     */
    @Min(1)
    @Max(200)
    private int pageSize = 10;

}
