package org.xuyu.check_out.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.xuyu.check_out.dto.PurchaseRequestDTO;
import org.xuyu.check_out.entity.PurchaseRequest;
import org.xuyu.check_out.entity.PurchaseRequestDetail;
import org.xuyu.check_out.mapper.PurchaseRequestDetailMapper;
import org.xuyu.check_out.mapper.PurchaseRequestMapper;
import org.xuyu.check_out.service.PurchaseRequestService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PurchaseRequestServiceImpl extends ServiceImpl<PurchaseRequestMapper, PurchaseRequest> implements PurchaseRequestService {

    @Autowired
    private PurchaseRequestMapper purchaseRequestMapper;

    @Autowired
    private PurchaseRequestDetailMapper detailMapper;

    /**
     * 新增采购申请（含明细）
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addPurchaseRequest(PurchaseRequestDTO dto) {
        // 1. 保存采购申请主表
        PurchaseRequest request = new PurchaseRequest();
        request.setApplicantId(dto.getApplicantId());
        request.setApplicantName(dto.getApplicantName());
        request.setPurchaseType(dto.getPurchaseType());
        request.setBudgetAmount(dto.getBudgetAmount());
        request.setApplyTime(LocalDateTime.now());
        request.setApprovalStatus("待审批"); // 初始状态：待审批
        request.setRemark(dto.getRemark());
        purchaseRequestMapper.insert(request);

        // 2. 保存采购明细（关联申请ID）
        for (PurchaseRequestDetail detail : dto.getDetailList()) {
            detail.setRequestId(request.getId());
            detailMapper.insert(detail);
        }
        return true;
    }

    /**
     * 分页查询采购申请
     */
    @Override
    public IPage<PurchaseRequest> getPurchaseRequestPage(
            Integer pageNum,
            Integer pageSize,
            String applicantName,
            String purchaseType
    ) {
        Page<PurchaseRequest> page = new Page<>(pageNum, pageSize);
        return purchaseRequestMapper.selectPageByCondition(page, applicantName, purchaseType);
    }

    /**
     * 根据申请ID查询详情（含明细）
     */
    @Override
    public PurchaseRequest getRequestWithDetail(Long requestId) {
        PurchaseRequest request = purchaseRequestMapper.selectById(requestId);
        if (request != null) {
            QueryWrapper<PurchaseRequestDetail> wrapper = new QueryWrapper<>();
            wrapper.eq("request_id", requestId);
            List<PurchaseRequestDetail> details = detailMapper.selectList(wrapper);
            request.setDetailList(details);
        }
        return request;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deletePurchaseRequest(Long requestId) {
        if (requestId == null) {
            return false;
        }

        // 1. 查询主表状态
        PurchaseRequest request = purchaseRequestMapper.selectById(requestId);
        if (request == null) {
            return false;
        }

        if (!"待审批".equals(request.getApprovalStatus())) {
            throw new RuntimeException("当前采购申请已审核，无法删除");
        }

        // 2. 删除明细
        QueryWrapper<PurchaseRequestDetail> detailWrapper = new QueryWrapper<>();
        detailWrapper.eq("request_id", requestId);
        detailMapper.delete(detailWrapper);

        // 3. 删除主表
        int rows = purchaseRequestMapper.deleteById(requestId);

        return rows > 0;
    }
}
