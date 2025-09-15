package org.xuyu.check_out.service.Impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.xuyu.check_out.dto.ReimbursementDTO;
import org.xuyu.check_out.entity.Reimbursement;
import org.xuyu.check_out.mapper.ReimbursementMapper;
import org.xuyu.check_out.service.ReimbursementService;
@Service
public class ReimbursementServiceImpl extends ServiceImpl<ReimbursementMapper, Reimbursement> implements ReimbursementService {
    @Override
    public Reimbursement submitReimbursement(ReimbursementDTO reimbursementDTO, MultipartFile invoiceFile) {

        return null;
    }

    @Override
    public IPage<Reimbursement> getReimbursementPage(Integer pageNum, Integer pageSize, Long userId, String reimburseStatus) {
        return null;
    }

    @Override
    public boolean approveReimbursement(Long reimburseId, String approveResult, String approveOpinion) {
        return false;
    }

    @Override
    public Reimbursement getReimbursementDetail(Long reimburseId) {
        return null;
    }
}
