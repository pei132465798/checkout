package org.xuyu.check_out.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.xuyu.check_out.entity.ReportPurchaseStat;

import java.util.List;
import java.util.Map;

public interface ReportPurchaseStatMapper extends BaseMapper<ReportPurchaseStat> {

    /**
     * 按月统计采购金额趋势
     * @return 月份-金额映射（如：{"202405": 10000, "202406": 15000}）
     */
    List<Map<String, Object>> selectMonthAmountTrend();

    /**
     * 统计各采购类型金额占比
     * @return 类型-金额映射
     */
    List<Map<String, Object>> selectTypeAmountRatio();

    /**
     * 统计各部门采购金额Top5
     * @return 部门-金额映射（按金额降序）
     */
    List<Map<String, Object>> selectDeptAmountTop5();

    /**
     * 查询指定日期的统计数据（避免重复统计）
     * @param statDate 统计日期
     * @return 统计数据列表
     */
    List<ReportPurchaseStat> selectByStatDate(@Param("statDate") String statDate);
}
