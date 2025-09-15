package org.xuyu.check_out.dto;

import lombok.Data;

@Data
public class ApprovalDTO {
    // 采购申请ID
    private Long requestId;
    // 审批节点（部门经理/财务/总经理）
    private String approvalNode;
    // 审批人ID
    private Long approverId;
    // 审批人姓名
    private String approverName;
    // 审批结果（同意/驳回）
    private String approvalResult;
    // 审批意见
    private String approvalOpinion;
}
