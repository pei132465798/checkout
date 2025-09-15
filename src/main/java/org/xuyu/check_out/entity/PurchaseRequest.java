package org.xuyu.check_out.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 采购申请主表实体
 * 对应表：purchase_request
 */
@Data
@TableName("purchase_request")
public class PurchaseRequest {

    /**
     * 申请ID（主键）
     * 对应文档：申请ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 申请人ID
     * 对应文档：申请人ID
     */
    private Long applicantId;

    /**
     * 申请人姓名
     * 对应文档：申请人姓名
     */
    private String applicantName;

    /**
     * 采购类型（办公用品/IT设备/市场活动等）
     * 对应文档：采购类型
     */
    private String purchaseType;

    /**
     * 预算金额
     * 对应文档：预算金额
     */
    private BigDecimal budgetAmount;

    /**
     * 申请时间
     * 对应文档：申请时间
     */
    private LocalDateTime applyTime;

    /**
     * 审批状态（待审批/审批中/已通过/已驳回）
     * 对应文档：审批状态
     */
    private String approvalStatus;

    /**
     * 备注说明
     * 对应文档：备注说明
     */
    private String remark;

    /**
     * 创建时间（MyBatis-Plus自动填充）
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间（MyBatis-Plus自动填充）
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private List<PurchaseRequestDetail> detailList;
}
