package com.example.uhai_pos_api.Modules.Sales.Service;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Modules.Account.Repository.AccountRepo;
import com.example.uhai_pos_api.Modules.Biller.Repository.BillerRepo;
import com.example.uhai_pos_api.Modules.Customer.Repository.CustomerRepo;
import com.example.uhai_pos_api.Modules.PaymentMethod.Service.PaymentService;
import com.example.uhai_pos_api.Modules.PosSetting.Repository.PosSettingRepo;
import com.example.uhai_pos_api.Modules.Product.Repository.ProductRepo;
import com.example.uhai_pos_api.Modules.RewardPointSetting.Repository.RewardPointSettingRepo;
import com.example.uhai_pos_api.Modules.Sales.Model.*;
import com.example.uhai_pos_api.Modules.Sales.Repository.SalesRepo;
import com.example.uhai_pos_api.Api.RequestHeaders;
import com.example.uhai_pos_api.Api.Dto.ApiLoyaltyResponse;
import com.example.uhai_pos_api.Api.HttpService;
import com.example.uhai_pos_api.Modules.Tax.Repository.TaxRepo;
import com.example.uhai_pos_api.Modules.Warehouse.Repository.WarehouseRepo;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;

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

    private final CustomerRepo customerRepo;
    private final ProductRepo productRepo;
    private final WarehouseRepo warehouseRepo;
    private final BillerRepo billerRepo;
    private final TaxRepo taxRepo;
    private final PaymentService paymentService;
    private final PosSettingRepo posSettingRepo;
    private final RewardPointSettingRepo rewardPointSettingRepo;
    private final AccountRepo accountRepo;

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

    @Override
    public ApiResponse getSalesInitialData(int posAccountId) {
        ApiResponse apiResponse = new ApiResponse<>();

        SalesInitModel salesInitModel = new SalesInitModel();
        salesInitModel.setCustomers(customerRepo.findActiveCustomersByPosAccountId(posAccountId));
        salesInitModel.setProducts(productRepo.findSalesProducts(posAccountId, 1));
        salesInitModel.setWarehouses(warehouseRepo.findByIsActiveAndPosAccountId(1, posAccountId));
        salesInitModel.setBillers(billerRepo.findByIsActiveAndPosAccountId(1, posAccountId));
        salesInitModel.setTaxes(taxRepo.findByIsActiveAndPosAccountId(1, posAccountId));
        salesInitModel.setPaymentMethods(paymentService.getPaymentMethods());
        salesInitModel.setPosSetting(posSettingRepo.findFirstByPosAccountId(posAccountId));
        salesInitModel.setRewardPointSetting(rewardPointSettingRepo.findFirstByOrderByIdAsc().orElse(null));
        salesInitModel.setDefaultAccounts(accountRepo.findByIsActiveAndPosAccountIdAndIsPayment(1, posAccountId, 1));

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Sales Initialization data fetched successfully");
        apiResponse.setData(salesInitModel);

        return apiResponse;
    }

}
