package org.xuyu.check_out.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.xuyu.check_out.entity.PurchaseRequestDetail;

import java.util.List;

public interface PurchaseRequestDetailMapper extends BaseMapper<PurchaseRequestDetail> {

    int insert(PurchaseRequestDetail detail);

}
