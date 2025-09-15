package org.xuyu.check_out.job;


import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.xuyu.check_out.entity.ReportPurchaseStat;
import org.xuyu.check_out.mapper.PurchaseOrderMapper;
import org.xuyu.check_out.mapper.ReportPurchaseStatMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Component
public class PurchaseStatJob implements Job {

    @Autowired
    private PurchaseOrderMapper orderMapper;

    @Autowired
    private ReportPurchaseStatMapper reportMapper;

    /**
     * 执行统计：每天凌晨统计前一天采购金额
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void execute(JobExecutionContext context) throws JobExecutionException {
        // 1. 获取前一天日期（格式：YYYY-MM-DD）
        LocalDate yesterday = LocalDate.now().minusDays(1);
        String statDate = yesterday.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String statMonth = yesterday.format(DateTimeFormatter.ofPattern("yyyyMM"));

        // 2. 检查是否已统计（避免重复执行）
        List<ReportPurchaseStat> existingStats = reportMapper.selectByStatDate(statDate);
        if (!existingStats.isEmpty()) {
            return; // 已统计，直接返回
        }

        // 3. 查询前一天采购数据（按部门+采购类型分组）
        List<Map<String, Object>> statData = orderMapper.selectYesterdayPurchaseData(statDate);

        // 4. 保存统计结果到报表表
        for (Map<String, Object> data : statData) {
            ReportPurchaseStat report = new ReportPurchaseStat();
            report.setStatDate(yesterday);
            report.setStatMonth(statMonth);
            report.setPurchaseType((String) data.get("purchase_type"));
            report.setDeptId((Long) data.get("dept_id"));
            report.setDeptName((String) data.get("dept_name"));
            report.setTotalAmount((BigDecimal) data.get("total_amount"));
            reportMapper.insert(report);
        }
    }
}
