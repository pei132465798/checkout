package org.xuyu.check_out.service;

import java.util.List;
import java.util.Map;

public interface ReportService {
    List<Map<String, Object>> getMonthAmountTrend();

    List<Map<String, Object>> getTypeAmountRatio();

    List<Map<String, Object>> getDeptAmountTop5();
}
