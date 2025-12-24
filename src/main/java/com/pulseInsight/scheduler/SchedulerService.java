package com.pulseInsight.scheduler;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class SchedulerService {


    //@Scheduled(fixedDelay = 10000)
   // @Scheduled(cron = "0/10 * * * * ?")
    public void test(){

        System.out.println ("scheduler 10 sec "+ LocalDateTime.now ());

    }
}
