package org.xuyu.check_out.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 采购明细表实体
 * 对应表：purchase_request_detail
 */
@Data
@TableName("purchase_request_detail")
public class PurchaseRequestDetail {

    /**
     * 明细ID（主键）
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 关联采购申请ID（外键）
     * 对应文档：一次申请包含多条采购明细（关联申请）
     */
    private Long requestId;

    /**
     * 物品名称
     * 对应文档：采购明细-物品名称
     */
    private String itemName;

    /**
     * 物品数量
     * 对应文档：采购明细-数量
     */
    private Integer quantity;

    /**
     * 物品单价
     * 对应文档：采购明细-单价
     */
    private BigDecimal unitPrice;

    /**
     * 物品总价（quantity*unit_price）
     * 对应文档：采购明细-总价
     */
    private BigDecimal totalPrice;

    /**
     * 创建时间（MyBatis-Plus自动填充）
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;


}
