package com.example.uhai_pos_api.Sales.Scheduler;

import com.example.uhai_pos_api.Sales.Service.SalesService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@Configuration
@EnableScheduling
@RequiredArgsConstructor
public class SalesScheduler {

    private final SalesService salesService;

    // @Scheduled(cron = "0 0 */3 * * *")
    // @Scheduled(fixedDelay = 20000)
    public void runPostPointsToLoyalty(){
        salesService.postPointsToLoyalty();
    }

}
