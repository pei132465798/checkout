package org.xuyu.check_out.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.xuyu.check_out.dto.ApprovalDTO;
import org.xuyu.check_out.entity.ApprovalRecord;
import org.xuyu.check_out.entity.PurchaseRequest;
import org.xuyu.check_out.entity.PurchaseOrder;
import org.xuyu.check_out.entity.PurchaseRequestDetail;
import org.xuyu.check_out.mapper.ApprovalRecordMapper;
import org.xuyu.check_out.mapper.PurchaseRequestMapper;
import org.xuyu.check_out.mapper.PurchaseOrderMapper;
import org.xuyu.check_out.mapper.PurchaseRequestDetailMapper;
import org.xuyu.check_out.service.ApprovalService;
import org.xuyu.check_out.utils.OrderNoGenerator;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApprovalServiceImpl extends ServiceImpl<ApprovalRecordMapper, ApprovalRecord> implements ApprovalService {

    @Autowired
    private ApprovalRecordMapper approvalRecordMapper;

    @Autowired
    private PurchaseRequestMapper purchaseRequestMapper;

    @Autowired
    private PurchaseRequestDetailMapper detailMapper;

    @Autowired
    private PurchaseOrderMapper orderMapper;



    /**
     * 提交审批（自动流转节点）
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean submitApproval(ApprovalDTO dto) {
        // 1. 保存审批记录
        ApprovalRecord record = new ApprovalRecord();
        record.setRequestId(dto.getRequestId());
        record.setApprovalNode(dto.getApprovalNode());
        record.setApproverId(dto.getApproverId());
        record.setApproverName(dto.getApproverName());
        record.setApprovalResult(dto.getApprovalResult());
        record.setApprovalOpinion(dto.getApprovalOpinion());
        record.setApprovalTime(LocalDateTime.now());
        approvalRecordMapper.insert(record);

        // 2. 更新采购申请状态
        PurchaseRequest request = purchaseRequestMapper.selectById(dto.getRequestId());
        if ("不同意".equals(dto.getApprovalResult())) {
            // 驳回：状态设为“已驳回”
            request.setApprovalStatus("已驳回");
        } else {
            // 同意：根据节点流转状态
            if ("部门经理".equals(dto.getApprovalNode())) {
                request.setApprovalStatus("审批中"); // 流转到财务审批
            } else if ("财务".equals(dto.getApprovalNode())) {
                request.setApprovalStatus("审批中"); // 流转到总经理审批
            } else if ("总经理".equals(dto.getApprovalNode())) {
                request.setApprovalStatus("已通过"); // 全部审批通过
                // 3. 审批通过：自动生成采购订单
                generatePurchaseOrder(dto.getRequestId());
            }
        }
        purchaseRequestMapper.updateById(request);
        return true;
    }

    /**
     * 生成采购订单（审批通过后）
     */
    private void generatePurchaseOrder(Long requestId) {
        // 1. 查询采购申请及明细
        PurchaseRequest request = purchaseRequestMapper.selectById(requestId);
        QueryWrapper<PurchaseRequestDetail> wrapper = new QueryWrapper<>();
        wrapper.eq("request_id", requestId);
        List<PurchaseRequestDetail> detailList = detailMapper.selectList(wrapper);

        // 2. 计算订单总金额（汇总明细总价）
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (PurchaseRequestDetail detail : detailList) {
            totalAmount = totalAmount.add(detail.getTotalPrice());
        }

        // 3. 保存采购订单
        PurchaseOrder order = new PurchaseOrder();
        order.setOrderNo(OrderNoGenerator.generateOrderNo()); // 生成唯一订单号
        order.setRequestId(requestId);
        order.setOrderTotalAmount(totalAmount);
        order.setOrderStatus("待付款"); // 初始状态：待付款
        orderMapper.insert(order);
    }

    /**
     * 查询申请的审批记录
     */
    @Override
    public List<ApprovalRecord> getApprovalRecords(Long requestId) {
        QueryWrapper<ApprovalRecord> wrapper = new QueryWrapper<>();
        wrapper.eq("request_id", requestId);
        wrapper.orderByAsc("approval_time"); // 按审批时间升序
        return approvalRecordMapper.selectList(wrapper);
    }
    @Override
    public IPage<PurchaseRequest> getPendingApprovals(Integer pageNum, Integer pageSize, Long approverId, String approvalNode) {
        // 分页构造器
        Page<PurchaseRequest> page = new Page<>(pageNum, pageSize);
        QueryWrapper<PurchaseRequest> wrapper = new QueryWrapper<>();
        if(approvalNode.equals("部门经理")){
            wrapper.eq("approval_status", "待审批");
        }else {
            wrapper.eq("approval_status", "审批中");
        }
        return purchaseRequestMapper.selectPage(page, wrapper);
    }
}
