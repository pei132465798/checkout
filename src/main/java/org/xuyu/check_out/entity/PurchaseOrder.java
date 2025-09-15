package org.xuyu.check_out.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 采购订单表实体
 * 对应表：purchase_order
 */
@Data
@TableName("purchase_order")
public class PurchaseOrder {

    /**
     * 订单ID（主键）
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 订单编号（唯一）
     * 对应文档：采购订单-订单编号
     */
    private String orderNo;

    /**
     * 关联采购申请ID（外键）
     * 对应文档：采购订单-申请信息（关联申请ID）
     */
    private Long requestId;

    /**
     * 订单总金额（汇总采购明细total_price）
     * 对应文档：采购订单-订单总金额
     */
    private BigDecimal orderTotalAmount;

    /**
     * 订单状态（待付款/已付款/已收货）
     * 对应文档：采购订单-状态
     */
    private String orderStatus;

    /**
     * 付款时间
     * 对应文档：付款与报销-财务付款操作（记录付款时间）
     */
    private LocalDateTime paymentTime;

    /**
     * 收货时间
     * 对应文档：采购订单-状态（已收货）关联时间
     */
    private LocalDateTime receiptTime;

    /**
     * 创建时间（MyBatis-Plus自动填充，审批通过自动生成订单）
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间（MyBatis-Plus自动填充）
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
