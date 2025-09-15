package org.xuyu.check_out.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.xuyu.check_out.dto.PurchaseRequestDTO;
import org.xuyu.check_out.entity.PurchaseRequest;

public interface PurchaseRequestService {
    boolean addPurchaseRequest(PurchaseRequestDTO dto);

    IPage<PurchaseRequest> getPurchaseRequestPage(Integer pageNum, Integer pageSize, String applicantName, String purchaseType);

    PurchaseRequest getRequestWithDetail(Long requestId);

    boolean deletePurchaseRequest(Long requestId);
}
