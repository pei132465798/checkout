package org.xuyu.check_out.service.Impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.xuyu.check_out.entity.OrderFile;
import org.xuyu.check_out.entity.PurchaseOrder;
import org.xuyu.check_out.mapper.PurchaseOrderMapper;
import org.xuyu.check_out.service.FileService;
import org.xuyu.check_out.service.PurchaseOrderService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PurchaseOrderServiceImpl extends ServiceImpl<PurchaseOrderMapper, PurchaseOrder> implements PurchaseOrderService {
    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @Autowired
    private FileService fileService;
    @Override
    public IPage<PurchaseOrder> getOrderPage(Integer pageNum, Integer pageSize, String orderStatus, Long applicantId) {

        return null;
    }

    @Override
    public List<OrderFile> getOrderFiles(Long orderId) {
        return null;
    }

    @Override
    public boolean updateOrderStatus(Long orderId, String orderStatus, String payAmount) {
        return false;
    }
}
