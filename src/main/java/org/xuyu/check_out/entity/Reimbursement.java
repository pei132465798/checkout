package org.xuyu.check_out.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 报销表实体
 * 对应表：reimbursement
 */
@Data
@TableName("reimbursement")
public class Reimbursement {

    /**
     * 报销ID（主键）
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 报销单号（唯一）
     * 对应文档：报销申请-唯一标识
     */
    private String reimbursementNo;

    /**
     * 关联采购订单ID（外键）
     * 对应文档：报销申请（关联订单）
     */
    private Long orderId;

    /**
     * 报销申请人ID
     * 对应文档：报销申请（申请人）
     */
    private Long applicantId;

    /**
     * 报销申请人姓名
     * 对应文档：报销申请（申请人）
     */
    private String applicantName;

    /**
     * 报销金额
     * 对应文档：报销申请（金额）
     */
    private BigDecimal reimbursementAmount;

    /**
     * 发票原始文件名
     * 对应文档：报销申请-上传发票文件（原始名称）
     */
    private String invoiceName;

    /**
     * 发票文件MinIO访问URL
     * 对应文档：报销申请-上传发票文件（保存URL）
     */
    private String invoiceUrl;

    /**
     * 报销状态（已提交/财务确认/报销完成）
     * 对应文档：报销申请-财务确认后报销完成
     */
    private String reimbursementStatus;

    /**
     * 财务确认时间
     * 对应文档：报销申请-财务确认（记录时间）
     */
    private LocalDateTime confirmTime;

    /**
     * 报销完成时间
     * 对应文档：报销申请-报销完成（记录时间）
     */
    private LocalDateTime completeTime;

    /**
     * 创建时间（MyBatis-Plus自动填充，提交报销时生成）
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间（MyBatis-Plus自动填充）
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
