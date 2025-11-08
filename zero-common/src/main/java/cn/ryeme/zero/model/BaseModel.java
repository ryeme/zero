package cn.ryeme.zero.model;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

/**
 * 基础模型.
 *
 * @author river
 */
@Data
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
    private Date gmtCreate;

    /**
     * 修改时间.
     */
    private Date gmtModified;

}
