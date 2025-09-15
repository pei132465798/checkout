package org.xuyu.check_out.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.xuyu.check_out.entity.PurchaseOrder;

import java.util.List;
import java.util.Map;

public interface PurchaseOrderMapper extends BaseMapper<PurchaseOrder> {
    int insert(PurchaseOrder order);

    List<Map<String, Object>> selectYesterdayPurchaseData(String statDate);
}
