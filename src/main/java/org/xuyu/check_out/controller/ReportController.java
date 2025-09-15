package org.xuyu.check_out.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.xuyu.check_out.service.ReportService;
import org.xuyu.check_out.utils.Result;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    /**
     * 获取按月采购金额趋势图数据
     */
    @GetMapping("/month-trend")
    public Result<List<Map<String, Object>>> getMonthAmountTrend() {
        List<Map<String, Object>> trendData = reportService.getMonthAmountTrend();
        return Result.success(trendData);
    }

    /**
     * 获取各采购类型金额占比数据
     */
    @GetMapping("/type-ratio")
    public Result<List<Map<String, Object>>> getTypeAmountRatio() {
        List<Map<String, Object>> ratioData = reportService.getTypeAmountRatio();
        return Result.success(ratioData);
    }

    /**
     * 获取各部门采购金额Top5数据
     */
    @GetMapping("/dept-top5")
    public Result<List<Map<String, Object>>> getDeptAmountTop5() {
        List<Map<String, Object>> top5Data = reportService.getDeptAmountTop5();
        return Result.success(top5Data);
    }
}
