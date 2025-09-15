package org.xuyu.check_out.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.xuyu.check_out.entity.PurchaseRequest;

public interface PurchaseRequestMapper extends BaseMapper<PurchaseRequest> {

    /**
     * 分页查询采购申请（支持模糊查询）
     * @param page 分页参数
     * @param applicantName 申请人姓名（模糊查询）
     * @param purchaseType 采购类型（精确查询）
     * @return 分页结果
     */
    IPage<PurchaseRequest> selectPageByCondition(
            Page<PurchaseRequest> page,
            @Param("applicantName") String applicantName,
            @Param("purchaseType") String purchaseType
    );
}
