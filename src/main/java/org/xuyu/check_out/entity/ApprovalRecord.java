package org.xuyu.check_out.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 审批记录表实体
 * 对应表：approval_record
 */
@Data
@TableName("approval_record")
public class ApprovalRecord {

    /**
     * 记录ID（主键）
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 关联采购申请ID（外键）
     * 对应文档：审批流程-关联采购申请
     */
    private Long requestId;

    /**
     * 审批节点（部门经理/财务/总经理）
     * 对应文档：审批流程-三步审批（部门经理→财务→总经理）
     */
    private String approvalNode;

    /**
     * 审批人ID
     * 对应文档：审批流程-审批人
     */
    private Long approverId;

    /**
     * 审批人姓名
     * 对应文档：审批流程-审批人
     */
    private String approverName;

    /**
     * 审批结果（同意/驳回）
     * 对应文档：审批流程-审批结果
     */
    private String approvalResult;

    /**
     * 审批意见
     * 对应文档：审批流程-审批意见
     */
    private String approvalOpinion;

    /**
     * 审批时间
     * 对应文档：审批流程-审批时间
     */
    private LocalDateTime approvalTime;

    /**
     * 创建时间（MyBatis-Plus自动填充）
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
