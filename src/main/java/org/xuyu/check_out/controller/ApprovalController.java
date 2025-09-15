package org.xuyu.check_out.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.xuyu.check_out.dto.ApprovalDTO;
import org.xuyu.check_out.entity.ApprovalRecord;
import org.xuyu.check_out.entity.PurchaseRequest;
import org.xuyu.check_out.service.ApprovalService;
import org.xuyu.check_out.utils.Result;

import java.util.List;

@RestController
@RequestMapping("/api/approval")
public class ApprovalController {

    @Autowired
    private ApprovalService approvalService;

    /**
     * 分页查询当前审批人的待审批申请
     * @param pageNum 页码（默认1）
     * @param pageSize 每页条数（默认10）
     * @param approverId 审批人ID（从登录态获取，此处简化为参数）
     * @param approvalNode 审批节点（部门经理/财务/总经理）
     * @return 待审批申请分页列表
     */
    @GetMapping("/pending")
    public Result<IPage<PurchaseRequest>> getPendingApprovals(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long approverId,
            @RequestParam String approvalNode
    ) {
        IPage<PurchaseRequest> pendingPage = approvalService.getPendingApprovals(pageNum, pageSize, approverId, approvalNode);
        return Result.success(pendingPage);
    }

    /**
     * 提交审批结果（同意/驳回）
     * @param approvalDTO 审批参数（申请ID、审批人、结果等）
     * @return 审批操作结果
     */
    @PostMapping("/submit")
    public Result<Boolean> submitApproval(@RequestBody ApprovalDTO approvalDTO) {
        // 校验参数（简化，实际需补充：申请ID非空、审批节点合法等）
        if (approvalDTO.getRequestId() == null || approvalDTO.getApprovalNode() == null) {
            return Result.paramError("审批参数不完整");
        }
        boolean success = approvalService.submitApproval(approvalDTO);
        return success ? Result.success(true) : Result.fail("审批提交失败");
    }

    /**
     * 查询某采购申请的完整审批记录
     * @param requestId 采购申请ID
     * @return 审批记录列表（按审批时间升序）
     */
    @GetMapping("/records/{requestId}")
    public Result<List<ApprovalRecord>> getApprovalRecords(@PathVariable Long requestId) {
        List<ApprovalRecord> records = approvalService.getApprovalRecords(requestId);
        return Result.success(records);
    }
}
