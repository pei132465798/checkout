package org.xuyu.check_out.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 采购统计报表表实体
 * 对应表：report_purchase_stat
 */
@Data
@TableName("report_purchase_stat")
public class ReportPurchaseStat {

    /**
     * 统计ID（主键）
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 统计日期（前一天）
     * 对应文档：Quartz定时任务每天凌晨统计前一天采购金额
     */
    private LocalDate statDate;

    /**
     * 统计月份（格式：YYYYMM，如202405）
     * 对应文档：按月统计采购金额趋势图（按月聚合）
     */
    private String statMonth;

    /**
     * 采购类型
     * 对应文档：各采购类型占比（按类型统计）
     */
    private String purchaseType;

    /**
     * 部门ID
     * 对应文档：各部门采购金额Top5（按部门统计）
     */
    private Long deptId;

    /**
     * 部门名称
     * 对应文档：各部门采购金额Top5（展示部门名称）
     */
    private String deptName;

    /**
     * 当日该类型+部门的采购总金额
     * 对应文档：统计采购金额（核心统计字段）
     */
    private BigDecimal totalAmount;

    /**
     * 统计生成时间（Quartz定时任务执行时间）
     * 对应文档：定时任务统计（记录生成时间）
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
