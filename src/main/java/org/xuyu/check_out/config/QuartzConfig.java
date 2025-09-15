package org.xuyu.check_out.config;


import org.quartz.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.xuyu.check_out.job.PurchaseStatJob;

@Configuration
public class QuartzConfig {

    /**
     * 定时任务：每天凌晨1点执行前一天采购统计
     */
    @Bean
    public JobDetail purchaseStatJobDetail() {
        return JobBuilder.newJob(PurchaseStatJob.class)
                .withIdentity("purchaseStatJob")
                .storeDurably()
                .build();
    }

    @Bean
    public Trigger purchaseStatTrigger() {
        //  cron表达式：0 0 1 * * ? （每天凌晨1点）
        CronScheduleBuilder scheduleBuilder = CronScheduleBuilder.cronSchedule("0 0 1 * * ?");
        return TriggerBuilder.newTrigger()
                .forJob(purchaseStatJobDetail())
                .withIdentity("purchaseStatTrigger")
                .withSchedule(scheduleBuilder)
                .build();
    }
}
