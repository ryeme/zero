package cn.ryeme.zero.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;

/**
 * 基础模型.
 *
 * @author river
 */
@Data
@EqualsAndHashCode(of = "id")
public class BaseModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 5369904352048808997L;

    /**
     * 主键Id.
     */
    private Long id;

    /**
     * 创建时间.
     */
    private Instant gmtCreate;

    /**
     * 修改时间.
     */
    private Instant gmtModified;

    /**
     * 逻辑删除.
     */
    private Boolean deleted;

}
