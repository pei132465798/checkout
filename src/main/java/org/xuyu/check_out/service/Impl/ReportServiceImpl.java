package org.xuyu.check_out.service.Impl;

import org.xuyu.check_out.service.ReportService;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
    @Override
    public List<Map<String, Object>> getMonthAmountTrend() {
        return null;
    }

    @Override
    public List<Map<String, Object>> getTypeAmountRatio() {
        return null;
    }

    @Override
    public List<Map<String, Object>> getDeptAmountTop5() {
        return null;
    }
}
