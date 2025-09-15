package org.xuyu.check_out.dto;

import lombok.Data;
import java.math.BigDecimal;

/**
 * 报销申请数据传输对象
 * 用于接收员工提交报销申请时的前端参数，关联订单信息并传递报销核心数据
 */
@Data
public class ReimbursementDTO {

    /**
     * 关联的采购订单ID
     * 需求依据：报销需“关联订单”，通过订单ID绑定采购业务，确保数据溯源
     */
    private Long orderId;

    /**
     * 报销金额
     * 需求依据：员工提交报销时需明确报销金额，需与订单金额或实际支出匹配
     */
    private BigDecimal reimburseAmount;

    /**
     * 申请人ID
     * 需求依据：关联提交报销的员工，用于权限控制（如员工仅能查看自己的报销）
     * 注：实际项目中可从登录态（如Token）解析，此处保留DTO字段便于前端传递或后端补全
     */
    private Long applicantId;

    /**
     * 申请人姓名
     * 需求依据：冗余存储申请人姓名，避免频繁关联用户表查询，提升报表或列表展示效率
     */
    private String applicantName;

    /**
     * 报销备注说明
     * 需求依据：支持员工补充报销相关说明（如“项目紧急采购垫付”“发票对应XX物品”等），可选填
     */
    private String remark;

    /**
     * 发票类型（如“增值税专用发票”“普通发票”）
     * 需求扩展：基于实际报销场景补充，便于财务分类管理发票，可选填
     */
    private String invoiceType;
}
