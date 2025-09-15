package org.xuyu.check_out.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.xuyu.check_out.entity.ApprovalRecord;

import java.util.List;

public interface ApprovalRecordMapper extends BaseMapper<ApprovalRecord> {
    int insert(ApprovalRecord record);

}
