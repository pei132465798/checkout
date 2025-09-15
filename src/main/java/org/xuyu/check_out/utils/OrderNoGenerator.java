package org.xuyu.check_out.utils;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

public class OrderNoGenerator {

    // 原子计数器（避免并发重复）
    private static final AtomicInteger COUNTER = new AtomicInteger(1);
    // 重置计数器（每天重置）
    private static String lastDate = getCurrentDate();

    /**
     * 生成订单编号：ORDER + 年月日 + 6位序列号（如：ORDER20240520000001）
     */
    public static synchronized String generateOrderNo() {
        String currentDate = getCurrentDate();
        // 跨天重置计数器
        if (!currentDate.equals(lastDate)) {
            COUNTER.set(1);
            lastDate = currentDate;
        }
        // 生成6位序列号（不足补0）
        String sequence = String.format("%06d", COUNTER.getAndIncrement());
        return "ORDER" + currentDate + sequence;
    }

    /**
     * 生成报销单号：REIMB + 年月日 + 6位序列号（如：REIMB20240520000001）
     */
    public static synchronized String generateReimbursementNo() {
        String currentDate = getCurrentDate();
        if (!currentDate.equals(lastDate)) {
            COUNTER.set(1);
            lastDate = currentDate;
        }
        String sequence = String.format("%06d", COUNTER.getAndIncrement());
        return "REIMB" + currentDate + sequence;
    }

    // 获取当前年月日（格式：YYYYMMDD）
    private static String getCurrentDate() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
    }
}
