package com.example.uhai_pos_api.Sales.Service;


import com.example.uhai_pos_api.Sales.Dto.LoyaltyEntries;
import com.example.uhai_pos_api.Sales.Dto.LoyaltyIntPoints;
import com.example.uhai_pos_api.Sales.Dto.LoyaltyPoints;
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
        List<LoyaltyIntPoints> loyaltyIntPointsList = salesRepo.getUnPostedLoyaltyPoints();

        if(loyaltyIntPointsList.isEmpty()) {
            logger.info("ENDING No points to post to Loyalty Service.............");
        }else {
            ArrayList<Integer> saleIdList = new ArrayList<>();
            loyaltyIntPointsList.forEach(point -> saleIdList.add(point.getSaleId()));

            logger.info("SaleId List => " + saleIdList);

            List<LoyaltyPoints> loyaltyPoints = loyaltyIntPointsList.stream()
                    .collect(Collectors.groupingBy(
                            LoyaltyIntPoints::getNationalId,
                            Collectors.collectingAndThen(
                                    Collectors.toList(),
                                    customerPointsList -> {
                                        LoyaltyIntPoints rec = customerPointsList.get(0);

                                        double totalPoints = customerPointsList.stream()
                                                .mapToDouble(LoyaltyIntPoints::getPoints)
                                                .sum();

                                        return LoyaltyPoints.builder()
                                                .loyaltyType("individual")
                                                .nationalId(rec.getNationalId())
                                                .groupId(rec.getGroupId())
                                                .totalPoints(totalPoints)
                                                .description("Loyalty points")
                                                .build();
                                    }
                            )
                    ))
                    .values()
                    .stream()
                    .toList();

            logger.info("Loyalty Points => " + loyaltyPoints);

            LoyaltyEntries loyaltyEntries = new LoyaltyEntries(loyaltyPoints);

            logger.info("Loyalty Entries => " + loyaltyEntries);

            webClient.post()
                    .uri(postPointsToLoyaltyUrl)
                    .headers(httpHeaders -> {
                        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
                        httpHeaders.add("x-messageId","AAASSSSKKKKK");
                        httpHeaders.add("x-correlation-conversationid", String.valueOf(UUID.randomUUID()));
                        httpHeaders.add("source-system","mobile-app");
                        httpHeaders.add("target-system", "uhai-loyalty-service");
                    })
                    .bodyValue(loyaltyEntries)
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
