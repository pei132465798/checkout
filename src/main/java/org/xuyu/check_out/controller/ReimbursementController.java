package org.xuyu.check_out.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.xuyu.check_out.dto.ReimbursementDTO;
import org.xuyu.check_out.entity.Reimbursement;
import org.xuyu.check_out.service.ReimbursementService;
import org.xuyu.check_out.utils.Result;

@RestController
@RequestMapping("/api/reimbursement")
public class ReimbursementController {

    @Autowired
    private ReimbursementService reimbursementService;

    /**
     * 员工提交报销申请（关联订单+上传发票）
     * @param reimbursementDTO 报销参数（订单ID、报销金额、备注等）
     * @param invoiceFile 发票文件（支持PDF/JPG/PNG）
     * @return 报销申请结果（含报销单号）
     */
    @PostMapping("/apply")
    public Result<Reimbursement> applyReimbursement(
            @ModelAttribute ReimbursementDTO reimbursementDTO,
            @RequestParam("invoiceFile") MultipartFile invoiceFile
    ) {
        // 校验核心参数
        if (reimbursementDTO.getOrderId() == null || reimbursementDTO.getReimburseAmount() == null) {
            return Result.paramError("报销订单ID、报销金额不能为空");
        }
        try {
            // 提交报销申请（含发票上传）
            Reimbursement reimbursement = reimbursementService.submitReimbursement(reimbursementDTO, invoiceFile);
            return Result.success(reimbursement);
        } catch (Exception e) {
            return Result.fail("报销申请提交失败：" + e.getMessage());
        }
    }

    /**
     * 分页查询报销列表（支持员工查自己的、财务查所有的）
     * @param pageNum 页码（默认1）
     * @param pageSize 每页条数（默认10）
     * @param userId 用户ID（员工查自己，财务传null查所有）
     * @param reimburseStatus 报销状态（待审核/已通过/已拒绝，非必传）
     * @return 报销列表分页结果
     */
    @GetMapping("/page")
    public Result<IPage<Reimbursement>> getReimbursementPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String reimburseStatus
    ) {
        IPage<Reimbursement> reimbursePage = reimbursementService.getReimbursementPage(pageNum, pageSize, userId, reimburseStatus);
        return Result.success(reimbursePage);
    }

    /**
     * 财务确认报销（审核通过/拒绝）
     * @param reimburseId 报销ID
     * @param approveResult 审核结果（已通过/已拒绝）
     * @param approveOpinion 审核意见（非必传）
     * @return 审核操作结果
     */
    @PutMapping("/approve/{reimburseId}")
    public Result<Boolean> approveReimbursement(
            @PathVariable Long reimburseId,
            @RequestParam String approveResult,
            @RequestParam(required = false) String approveOpinion
    ) {
        // 校验审核结果合法性
        if (!"已通过".equals(approveResult) && !"已拒绝".equals(approveResult)) {
            return Result.paramError("审核结果仅支持“已通过”或“已拒绝”");
        }
        boolean success = reimbursementService.approveReimbursement(reimburseId, approveResult, approveOpinion);
        return success ? Result.success(true) : Result.fail("报销审核操作失败");
    }

    /**
     * 查询单个报销详情（含发票URL、关联订单信息）
     * @param reimburseId 报销ID
     * @return 报销详情
     */
    @GetMapping("/detail/{reimburseId}")
    public Result<Reimbursement> getReimbursementDetail(@PathVariable Long reimburseId) {
        Reimbursement reimbursement = reimbursementService.getReimbursementDetail(reimburseId);
        return Result.success(reimbursement);
    }
}
