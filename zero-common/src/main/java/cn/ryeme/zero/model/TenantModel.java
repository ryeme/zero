package cn.ryeme.zero.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 租户模型.
 *
 * @author River Liu
 * @version v1 2026/5/9 20:24
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class TenantModel extends BaseModel {

    @Serial
    private static final long serialVersionUID = 7038143203584396663L;

    /**
     * 租户ID
     */
    private Long tenantId;
}
