package org.xuyu.check_out.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.web.multipart.MultipartFile;
import org.xuyu.check_out.dto.ReimbursementDTO;
import org.xuyu.check_out.entity.Reimbursement;

public interface ReimbursementService {
    Reimbursement submitReimbursement(ReimbursementDTO reimbursementDTO, MultipartFile invoiceFile);

    IPage<Reimbursement> getReimbursementPage(Integer pageNum, Integer pageSize, Long userId, String reimburseStatus);

    boolean approveReimbursement(Long reimburseId, String approveResult, String approveOpinion);

    Reimbursement getReimbursementDetail(Long reimburseId);
}
