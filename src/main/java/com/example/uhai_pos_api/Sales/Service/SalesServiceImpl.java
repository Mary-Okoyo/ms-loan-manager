package com.example.uhai_pos_api.Sales.Service;


import com.example.uhai_pos_api.Sales.Dto.LoyaltyEntries;
import com.example.uhai_pos_api.Sales.Dto.LoyaltyIntPoints;
import com.example.uhai_pos_api.Sales.Dto.LoyaltyPoints;
import com.example.uhai_pos_api.Sales.Repository.SalesRepo;
import com.example.uhai_pos_api.utils.api.RequestHeaders;
import com.example.uhai_pos_api.common.dto.ApiLoyaltyResponse;
import com.example.uhai_pos_api.utils.api.HttpService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SalesServiceImpl implements SalesService {

    @Value("${post-points-to-loyalty-url}")
    String postPointsToLoyaltyUrl;

    private final SalesRepo salesRepo;
    private final HttpService httpService;
    private final ObjectMapper objectMapper;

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

            String response = httpService.sendRequest(
                    postPointsToLoyaltyUrl,
                    HttpMethod.POST,
                    RequestHeaders.loyalty,
                    loyaltyEntries,
                    String.class
            ).block();

            logger.info("Post-Points-to-Loyalty Response: " + response);

            try {
               ApiLoyaltyResponse apiResponse = objectMapper.readValue(response, ApiLoyaltyResponse.class);

              if (apiResponse.getCode() == 200) {
                  salesRepo.updatePostedSales(saleIdList);
                  logger.info("ENDING Posting points successfully integrated to Loyalty Service.");
              }
              else {
                  logger.info("ENDING Posting points failed. Status Code =>" + apiResponse.getCode() + " Error Message => " + apiResponse.getMessage());
              }

            } catch(JsonProcessingException jpe){
                logger.info("Error Deserializing Post-Loyalty-Points Response: " + jpe.getMessage());
            }

//            webClient.post()
//                    .uri(postPointsToLoyaltyUrl)
//                    .headers(httpHeaders -> {
//                        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
//                        httpHeaders.add("x-messageId", "AAASSSSKKKKK");
//                        httpHeaders.add("x-correlation-conversationid", String.valueOf(UUID.randomUUID()));
//                        httpHeaders.add("source-system", "mobile-app");
//                        httpHeaders.add("target-system", "uhai-loyalty-service");
//                    })
//                    .bodyValue(loyaltyEntries)
//                    .exchangeToMono(res -> res.bodyToMono(String.class))
//                    .doOnNext(response -> {
//                        logger.info("Post-Loyalty-Points Response: " + response);
//                    })
//                    .publishOn(Schedulers.boundedElastic())
//                    .flatMap(response -> {
//                        try {
//                            ApiLoyaltyResponse apiResponse = objectMapper.readValue(response, ApiLoyaltyResponse.class);
//                            if (apiResponse.getCode() == 200) {
//                                salesRepo.updatePostedSales(saleIdList);
//                                logger.info("ENDING Posting points successfully integrated to Loyalty Service.");
//                            }
//                            else {
//                                logger.info("ENDING Posting points failed. Status Code =>" + apiResponse.getCode() + " Error Message => " + apiResponse.getMessage());
//                            }
//                            return Mono.just(apiResponse);
//                        } catch(JsonProcessingException jpe){
//                            return Mono.error(new Exception("Error Deserializing Post-Loyalty-Points Response: " + jpe.getMessage()));
//                        }
//                    })
//                    .doOnError(error -> {
//                        logger.info("ENDING Error while calling Loyalty Service: " + error.getMessage());
//                    })
//                    .subscribe();

        }

    }

}
