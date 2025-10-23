package com.example.uhai_pos_api.Modules.Sales.Service;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Modules.Account.Entity.AccountEntity;
import com.example.uhai_pos_api.Modules.Account.Repository.AccountRepo;
import com.example.uhai_pos_api.Modules.Biller.Repository.BillerRepo;
import com.example.uhai_pos_api.Modules.Customer.Entity.CustomerEntity;
import com.example.uhai_pos_api.Modules.Customer.Repository.CustomerRepo;
import com.example.uhai_pos_api.Modules.Payment.Entity.PaymentEntity;
import com.example.uhai_pos_api.Modules.Payment.Repository.PaymentRepo;
import com.example.uhai_pos_api.Modules.PaymentMethod.Service.PaymentService;
import com.example.uhai_pos_api.Modules.PosSetting.Repository.PosSettingRepo;
import com.example.uhai_pos_api.Modules.Product.Entity.ProductEntity;
import com.example.uhai_pos_api.Modules.Product.Repository.ProductRepo;
import com.example.uhai_pos_api.Modules.ProductSales.Entity.ProductSalesEntity;
import com.example.uhai_pos_api.Modules.ProductSales.Repository.ProductSalesRepo;
import com.example.uhai_pos_api.Modules.ProductWarehouse.Entity.ProductWarehouseEntity;
import com.example.uhai_pos_api.Modules.ProductWarehouse.Repository.ProductWarehouseRepo;
import com.example.uhai_pos_api.Modules.RewardPointSetting.Entity.RewardPointSettingEntity;
import com.example.uhai_pos_api.Modules.RewardPointSetting.Repository.RewardPointSettingRepo;
import com.example.uhai_pos_api.Modules.Sales.Dto.CartItemDto;
import com.example.uhai_pos_api.Modules.Sales.Dto.ProcessSalesDto;
import com.example.uhai_pos_api.Modules.Sales.Entity.SalesEntity;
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
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
    private final ProductSalesRepo productSalesRepo;
    private final ProductWarehouseRepo productWarehouseRepo;
    private final PaymentRepo paymentRepo;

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

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ApiResponse processSales(ProcessSalesDto processSalesDto, Integer posAccountId, Integer userId) throws Exception {
        ApiResponse apiResponse = new ApiResponse();
        try {
            Map<String, Object> finalTotals = calculateFinalTotals(processSalesDto.getCartItems());

            SalesEntity savedSale = createSaleRecord(processSalesDto, finalTotals, posAccountId, userId);

            createProductSalesRecords(savedSale.getId(), processSalesDto.getCartItems(), posAccountId, processSalesDto.getWarehouseId());

            createPaymentRecord(savedSale.getId(), userId, processSalesDto, posAccountId, (Double) finalTotals.get("grandTotal"));

            updateCustomerLoyalty(processSalesDto.getCustomerId(), (Double) finalTotals.get("grandTotal"));

            distributeProfitToAccounts(savedSale.getId(), (Double) finalTotals.get("grandTotal"), posAccountId);

            apiResponse.setStatusCode("0");
            apiResponse.setMessage("Sale processed successfully");
            return apiResponse;
        } catch(Exception e){
            throw new Exception("Sale Processing failed: " + e.getMessage());
        }
    }

    private Map<String, Object> calculateFinalTotals(List<CartItemDto> cartItems) {
        Integer totalQuantity = 0;
        Double totalPrice = 0.0;
        Double totalTax = 0.0;
        Double totalDiscount = 0.0;

        for (CartItemDto item : cartItems) {
            totalQuantity += item.getQuantity();
            totalPrice += item.getSubTotal();
            totalTax += item.getTaxAmount();
            totalDiscount += item.getDiscountAmount();
        }

        Double grandTotal = totalPrice + totalTax;

        return Map.of(
                "totalQuantity", totalQuantity,
                "totalPrice", totalPrice,
                "totalTax", totalTax,
                "totalDiscount", totalDiscount,
                "grandTotal", grandTotal
        );
    }

    private SalesEntity createSaleRecord(ProcessSalesDto processSalesDto, Map<String, Object> finalTotals, Integer posAccountId, Integer userId){
        SalesEntity salesEntity = new SalesEntity();

        salesEntity.setReferenceNo(processSalesDto.getReferenceNo());
        salesEntity.setUserId(userId);
        salesEntity.setCashRegisterId(getCurrentCashRegister(userId));
        salesEntity.setCustomerId(processSalesDto.getCustomerId());
        salesEntity.setWarehouseId(processSalesDto.getWarehouseId());
        salesEntity.setBillerId(processSalesDto.getBillerId());
        salesEntity.setItem(processSalesDto.getCartItems().size());
        salesEntity.setTotalQuantity((BigDecimal) finalTotals.get("totalQuantity"));
        salesEntity.setTotalPrice((BigDecimal) finalTotals.get("totalPrice"));
        salesEntity.setTotalTax((BigDecimal) finalTotals.get("totalTax"));
        salesEntity.setTotalDiscount((BigDecimal) finalTotals.get("totalDiscount"));
        salesEntity.setGrandTotal((BigDecimal) finalTotals.get("grandTotal"));
        salesEntity.setPaidAmount(BigDecimal.valueOf(processSalesDto.getPaidAmount()));

        //Payment status: 4 = Paid, 3 = Partial
        salesEntity.setPaymentStatus(processSalesDto.getPaidAmount() >= (Double) finalTotals.get("grandTotal") ? 4 : 3);

        salesEntity.setSaleStatus(1);       //Completed
        salesEntity.setCurrencyId(4);      //KES
        salesEntity.setExchangeRate(BigDecimal.valueOf(1));
        salesEntity.setPosAccountId(posAccountId);
        salesEntity.setPaymentMethod(processSalesDto.getPaymentMethod());

        return salesRepo.save(salesEntity);

    }

    private void createProductSalesRecords(Integer saleId, List<CartItemDto> cartItems, Integer posAccountId, Integer warehouseId){
        for (CartItemDto item: cartItems) {
            ProductSalesEntity productSalesEntity = new ProductSalesEntity();

            productSalesEntity.setSaleId(saleId);
            productSalesEntity.setProductId(item.getProductId());
            productSalesEntity.setQuantity(BigDecimal.valueOf(item.getQuantity()));
            productSalesEntity.setSaleUnitId(1); //Default unit
            productSalesEntity.setNetUnitPrice(item.getNetUnitPrice());
            productSalesEntity.setDiscount(BigDecimal.valueOf(item.getDiscountAmount()));
            productSalesEntity.setTaxRate(item.getTaxRate());
            productSalesEntity.setTax(BigDecimal.valueOf(item.getTaxAmount()));
            productSalesEntity.setTotal(item.getTotal());
            productSalesEntity.setPosAccountId(posAccountId);

            productSalesRepo.save(productSalesEntity);

            updateProductStock(item.getProductId(), warehouseId, Double.valueOf(item.getQuantity()));
        }
    }

    private void updateProductStock(Integer productId, Integer warehouseId, Double quantity){
        ProductWarehouseEntity productWarehouseEntity = productWarehouseRepo.findFirstByProductIdAndWarehouseId(productId, warehouseId)
                                                              .orElseThrow(() -> new NoSuchElementException("Product Warehouse not found for the Sales"));
        productWarehouseEntity.setQuantity(productWarehouseEntity.getQuantity() - quantity);
        productWarehouseRepo.save(productWarehouseEntity);

        ProductEntity productEntity = productRepo.findById(productId)
                .orElseThrow(() -> new NoSuchElementException("Product not found for the Sales"));

        productEntity.setQuantity(productEntity.getQuantity() - quantity);
        productRepo.save(productEntity);
    }

    private void createPaymentRecord(Integer saleId, Integer userId, ProcessSalesDto processSalesDto, Integer posAccountId, Double grandTotal){
        PaymentEntity paymentEntity = new PaymentEntity();
        paymentEntity.setPaymentReference("spr-"  + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")));
        paymentEntity.setUserId(userId);
        paymentEntity.setSaleId(saleId);
        paymentEntity.setCashRegisterId(getCurrentCashRegister(userId));
        paymentEntity.setAccountId(getPaymentAccount(processSalesDto.getPaymentMethod()));
        paymentEntity.setAmount(processSalesDto.getPaidAmount());
        paymentEntity.setChange(Math.max(0, processSalesDto.getPaidAmount() - grandTotal));
        paymentEntity.setPayingMethod(processSalesDto.getPaymentMethod());
        paymentEntity.setPosAccountId(posAccountId);

        paymentRepo.save(paymentEntity);
    }

    private void updateCustomerLoyalty(Long customerId, Double grandTotal){
        RewardPointSettingEntity rewardPointSettingFromDb = rewardPointSettingRepo.findFirstByOrderByIdAsc()
                                                                  .orElseThrow(() -> new NoSuchElementException("Reward Point Setting not found"));

        CustomerEntity customerFromDb = customerRepo.findById(customerId)
                                           .orElseThrow(() -> new EntityNotFoundException("Customer not found"));

        if(rewardPointSettingFromDb.isActive() && grandTotal >= rewardPointSettingFromDb.getMinimumAmount()){
            double pointsEarned = Math.floor(grandTotal / rewardPointSettingFromDb.getPerPointAmount());
            customerFromDb.setLoyaltyPoints(customerFromDb.getLoyaltyPoints() + (int) pointsEarned);
            customerRepo.save(customerFromDb);
        }

    }

    private void distributeProfitToAccounts(Integer saleId, Double grandTotal, Integer posAccountId){
        List<AccountEntity> accountsFromDb = accountRepo.findByPosAccountIdAndPercentageNotNullAndPercentageGreaterThan(posAccountId, 0);

        for(AccountEntity accountEntity: accountsFromDb){
            double balance = (grandTotal * accountEntity.getPercentage()) / 100;
            accountEntity.setBalance(BigDecimal.valueOf(balance));
            accountRepo.save(accountEntity);
        }
    }

}
