package com.example.uhai_pos_api.Sales.Service;


import com.example.uhai_pos_api.Sales.Dto.LoyaltyPoints;
import com.example.uhai_pos_api.Sales.Dto.LoyaltySummary;
import com.example.uhai_pos_api.Sales.Repository.SalesRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.scheduler.Schedulers;
import java.util.*;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SalesServiceImpl implements SalesService {

    @Value("${post-points-to-loyalty-url}")
    String postPointsToLoyaltyUrl;

    private final SalesRepo salesRepo;
    private final WebClient webClient;

    Logger logger = Logger.getLogger(SalesServiceImpl.class.getName());

    public void postPointsToLoyalty() {
        logger.info("STARTING Posting points to Loyalty Service.............");
        List<LoyaltyPoints> loyaltyPointsList = salesRepo.getUnPostedLoyaltyPoints();

        if(loyaltyPointsList.isEmpty()) {
            logger.info("ENDING No points to post to Loyalty Service.............");
        }else {
            ArrayList<Integer> saleIdList = new ArrayList<>();
            loyaltyPointsList.forEach(point -> saleIdList.add(point.getSaleId()));

            logger.info("SaleId List => " + saleIdList);

            List<LoyaltySummary> loyaltySummaries = loyaltyPointsList.stream()
                    .collect(Collectors.groupingBy(
                            LoyaltyPoints::getCustomerId,
                            Collectors.collectingAndThen(
                                    Collectors.toList(),
                                    customerPointsList -> {
                                        LoyaltyPoints any = customerPointsList.get(0);
                                        double totalPoints = customerPointsList.stream()
                                                .mapToDouble(LoyaltyPoints::getPoints)
                                                .sum();
                                        return new LoyaltySummary(any.getGroupId(), any.getCustomerId(), totalPoints);
                                    }
                            )
                    ))
                    .values()
                    .stream()
                    .toList();

            logger.info("Loyalty Summaries => " + loyaltySummaries);

            webClient.post()
                    .uri(postPointsToLoyaltyUrl)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(loyaltySummaries)
                    .retrieve()
                    .bodyToMono(String.class)
                    .publishOn(Schedulers.boundedElastic())
                    .doOnNext(response -> {
                        salesRepo.updatePostedSales(saleIdList);
                        logger.info("ENDING Posting points successfully integrated to Loyalty Service.............");
                    })
                    .doOnError(error -> {
                        logger.info("ENDING Posting points failed integration to Loyalty Service: " + error.getMessage());
                    })
                    .subscribe();
        }

    }

}
