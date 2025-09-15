package org.xuyu.check_out.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.xuyu.check_out.entity.OrderFile;
import org.xuyu.check_out.entity.PurchaseOrder;

import java.util.List;

public interface PurchaseOrderService {
    IPage<PurchaseOrder> getOrderPage(Integer pageNum, Integer pageSize, String orderStatus, Long applicantId);

    List<OrderFile> getOrderFiles(Long orderId);


    boolean updateOrderStatus(Long orderId, String orderStatus, String payAmount);
}
