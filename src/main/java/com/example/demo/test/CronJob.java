package com.example.demo.test;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;


@Component
public class CronJob {

    @Scheduled(cron = "0 0 6 * * *")
    public void runAtSixAM() {
        System.out.println("Cron job running at 6 AM");
    
    }
}
