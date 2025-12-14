package com.delivery.batch.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class BatchScheduler {

    private final JobLauncher jobLauncher;
    private final Job dailyPerformanceReportJob;

    @Scheduled(cron = "${batch.cron.daily-report}")
    public void runDailyPerformanceReport() {
        try {
            log.info("Starting daily performance report job");
            JobParameters jobParameters = new JobParametersBuilder()
                    .addLong("time", System.currentTimeMillis())
                    .toJobParameters();

            jobLauncher.run(dailyPerformanceReportJob, jobParameters);
            log.info("Daily performance report job completed successfully");
        } catch (Exception e) {
            log.error("Error running daily performance report job: {}", e.getMessage(), e);
        }
    }
}
