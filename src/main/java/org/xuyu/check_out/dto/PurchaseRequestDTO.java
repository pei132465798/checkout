package org.xuyu.check_out.dto;

import lombok.Data;
import org.xuyu.check_out.entity.PurchaseRequestDetail;

import java.math.BigDecimal;
import java.util.List;

@Data
public class PurchaseRequestDTO {
    // 申请人ID
    private Long applicantId;
    // 申请人姓名
    private String applicantName;
    // 采购类型
    private String purchaseType;
    // 预算金额
    private BigDecimal budgetAmount;
    // 备注说明
    private String remark;
    // 采购明细列表
    private List<PurchaseRequestDetail> detailList;
}
