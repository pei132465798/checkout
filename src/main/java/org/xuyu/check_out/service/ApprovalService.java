package org.xuyu.check_out.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.xuyu.check_out.dto.ApprovalDTO;
import org.xuyu.check_out.entity.ApprovalRecord;
import org.xuyu.check_out.entity.PurchaseRequest;

import java.util.List;

public interface ApprovalService {
    IPage<PurchaseRequest> getPendingApprovals(Integer pageNum, Integer pageSize, Long approverId, String approvalNode);

    boolean submitApproval(ApprovalDTO approvalDTO);

    List<ApprovalRecord> getApprovalRecords(Long requestId);
}
