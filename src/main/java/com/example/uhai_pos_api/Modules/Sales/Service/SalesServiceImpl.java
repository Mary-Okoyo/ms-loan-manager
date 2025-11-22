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
import com.example.uhai_pos_api.Modules.Product.Model.ProductSearchModel;
import com.example.uhai_pos_api.Modules.Product.Repository.Dto.ProductSearchInt;
import com.example.uhai_pos_api.Modules.Product.Repository.ProductRepo;
import com.example.uhai_pos_api.Modules.ProductSales.Entity.ProductSalesEntity;
import com.example.uhai_pos_api.Modules.ProductSales.Repository.ProductSalesRepo;
import com.example.uhai_pos_api.Modules.ProductWarehouse.Entity.ProductWarehouseEntity;
import com.example.uhai_pos_api.Modules.ProductWarehouse.Repository.ProductWarehouseRepo;
import com.example.uhai_pos_api.Modules.RewardPointSetting.Entity.RewardPointSettingEntity;
import com.example.uhai_pos_api.Modules.RewardPointSetting.Repository.RewardPointSettingRepo;
import com.example.uhai_pos_api.Modules.Sales.Dto.*;
import com.example.uhai_pos_api.Modules.Sales.Entity.SalesEntity;
import com.example.uhai_pos_api.Modules.Sales.Model.*;
import com.example.uhai_pos_api.Modules.Sales.Repository.SalesRepo;
import com.example.uhai_pos_api.Api.RequestHeaders;
import com.example.uhai_pos_api.Api.Dto.ApiLoyaltyResponse;
import com.example.uhai_pos_api.Api.HttpService;
import com.example.uhai_pos_api.Modules.Tax.Repository.TaxRepo;
import com.example.uhai_pos_api.Modules.Warehouse.Repository.WarehouseRepo;
import com.example.uhai_pos_api.Security.auth.SecurityUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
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

        InitialSalesModel initialSalesModel = new InitialSalesModel();
        initialSalesModel.setCustomers(customerRepo.findActiveCustomersByPosAccountId(posAccountId));
        initialSalesModel.setProducts(productRepo.findSalesProducts(posAccountId, 1));
        initialSalesModel.setWarehouses(warehouseRepo.findByIsActiveAndPosAccountId(1, posAccountId));
        initialSalesModel.setBillers(billerRepo.findByIsActiveAndPosAccountId(1, posAccountId));
        initialSalesModel.setTaxes(taxRepo.findByIsActiveAndPosAccountId(1, posAccountId));
        initialSalesModel.setPaymentMethods(paymentService.getPaymentMethods());
        initialSalesModel.setPosSetting(posSettingRepo.findFirstByPosAccountId(posAccountId));
        initialSalesModel.setRewardPointSetting(rewardPointSettingRepo.findFirstByOrderByIdAsc().orElse(null));
        initialSalesModel.setDefaultAccounts(accountRepo.findByIsActiveAndPosAccountIdAndIsPayment(1, posAccountId, 1));

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Sales Initialization data fetched successfully");
        apiResponse.setData(initialSalesModel);

        return apiResponse;
    }

    @Override
    public ApiResponse searchProducts(Integer posAccountId, Integer warehouseId, String search) {
        List<ProductSearchInt> products = productRepo.searchRealTimeStock(posAccountId, warehouseId, "%"+search+"%");

        if(products.isEmpty())
            throw new NoSuchElementException("Product searched not found");

        List<ProductSearchModel> productSearchModels = products.stream().map(p -> new ProductSearchModel(
                p.getId(),
                p.getName(),
                p.getCode(),
                p.getPrice(),
                p.getCategoryName() != null ? p.getCategoryName() : "",
                p.getBrandTitle() != null ? p.getBrandTitle() : "",
                p.getStockQuantity() != null ? p.getStockQuantity() : 0.0,
                p.getStockPrice() != null ? p.getStockPrice() : p.getPrice(),
                p.getTaxRate() != null ? p.getTaxRate() : 0.0,
                p.getTaxMethod(),
                p.getStockQuantity().compareTo(0.0) > 0
        )).toList();

        ApiResponse apiResponse = new ApiResponse();

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Product search done successfully");
        apiResponse.setData(productSearchModels);

        return apiResponse;
    }

    @Override
    public ApiResponse addToCart(AddToCartRequest addToCartRequest) {
        ProductEntity product = productRepo.findProductWithTaxAndWarehouse(addToCartRequest.getProductId(), addToCartRequest.getWarehouseId())
                .orElseThrow(() -> new NoSuchElementException("Product not found"));

//        CustomerEntity customer = customerRepo.findCustomerWithGroup(addToCartRequest.getCustomerId())
//                .orElseThrow(() -> new NoSuchElementException("Customer not found"));

        CustomerEntity customer = new CustomerEntity();

        ProductWarehouseEntity stock = productWarehouseRepo.findFirstByProductIdOrderByIdDesc(addToCartRequest.getProductId())
                                                  .orElseThrow(() -> new NoSuchElementException("Latest product warehouse record not found"));

        // Check stock availability
        if(stock.getQuantity() < addToCartRequest.getQuantity()){
            double available = stock.getQuantity() > 0 ? stock.getQuantity() : 0;
            throw new IllegalArgumentException("'Insufficient stock. Available: " + available);
        }

        //Calculate pricing
        ProductPricingModel productPricingModel = calculateProductPricing(product, customer, addToCartRequest.getQuantity());

        CartItemModel cartItemModel = CartItemModel.builder()
                .productId(product.getId())
                .productName(product.getName())
                .productCode(product.getCode())
                .quantity(addToCartRequest.getQuantity())
                .unitPrice(productPricingModel.getUnitPrice())
                .netUnitPrice(productPricingModel.getNetUnitPrice())
                .taxRate(productPricingModel.getTaxRate())
                .taxAmount(productPricingModel.getTaxAmount())
                .discountRate(productPricingModel.getDiscountRate())
                .discountAmount(productPricingModel.getDiscountAmount())
                .subTotal(productPricingModel.getSubTotal())
                .total(productPricingModel.getTotal())
                .build();

        CartItemDto cartItemDto = CartItemDto.builder()
                        .subTotal(cartItemModel.getSubTotal())
                        .discountAmount(cartItemModel.getDiscountAmount())
                        .quantity(cartItemModel.getQuantity())
                        .taxAmount(cartItemModel.getTaxAmount())
                        .build();

        CartSummaryModel cartSummaryModel = calculateCartSummary(List.of(cartItemDto), addToCartRequest.getCustomerId());

        ApiResponse apiResponse = new ApiResponse();

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Product added to cart");
        apiResponse.setData("cartItem: \n{" + productPricingModel + "\n}, " +
                            "cartSummary: \n" + cartSummaryModel +  "\n}");

        return apiResponse;
    }

    private ProductPricingModel calculateProductPricing(ProductEntity productEntity, CustomerEntity customerEntity, Double quantity){
         BigDecimal basePrice = productEntity.getPrice();

         //double customerDiscount = customerEntity.getCustomerGroup().getPercentage() != null ? Double.parseDouble(customerEntity.getCustomerGroup().getPercentage()) : 0;
        double customerDiscount = 0;
        double discountAmount = (basePrice.doubleValue() * customerDiscount) / 100;
         double priceAfterDiscount = basePrice.doubleValue() - discountAmount;

         double taxRate = productEntity.getTaxEntity().getRate() != null ? productEntity.getTaxEntity().getRate().doubleValue() : 0;
         double taxAmount = 0;
         double netUnitPrice = 0;

         if(productEntity.getTaxMethod() == 1){
             //Exclusive tax
             taxAmount = (priceAfterDiscount * taxRate) / 100;
             netUnitPrice = priceAfterDiscount;
         }else{
             //Inclusive tax
             netUnitPrice = priceAfterDiscount / (1 + taxRate / 100);
             taxAmount = priceAfterDiscount - netUnitPrice;
         }

         double subTotal = netUnitPrice * quantity;
         double total = subTotal + taxAmount;

         return ProductPricingModel.builder()
                 .unitPrice(total)
                 .netUnitPrice(netUnitPrice)
                 .taxRate(taxRate)
                 .taxAmount(taxAmount)
                 .discountRate(customerDiscount)
                 .discountAmount(discountAmount * quantity)
                 .subTotal(subTotal)
                 .total(total)
                 .build();
    }

    @Override
    public ApiResponse getCartSummary(List<CartItemDto> cartItemDtoList, Long customerId) {
        return ApiResponse.builder()
                  .statusCode("0")
                  .message("Cart Summary done successfully")
                  .data(calculateCartSummary(cartItemDtoList, customerId))
                  .build();

    }

    private CartSummaryModel calculateCartSummary(List<CartItemDto> cartItemDtoList, Long customerId){
        List<CartItemDto> items = new ArrayList<>();

        double subTotal = 0;
        double taxTotal = 0;
        double discountTotal = 0;
        int itemsCount = 0;

        for (CartItemDto item : cartItemDtoList) {
            subTotal += item.getSubTotal();
            taxTotal += item.getTaxAmount();
            discountTotal += item.getDiscountAmount();
            itemsCount += item.getQuantity();
            items.add(item);
        }

        double grandTotal = subTotal + taxTotal;

        customerRepo.findById(customerId).orElseThrow(() -> new NoSuchElementException("Customer not found"));

        CalcLoyaltyPointsRequest calcLoyaltyPointsRequest = new CalcLoyaltyPointsRequest(grandTotal, customerId);

        //double loyaltyPoints = calculateLoyaltyPoints(calcLoyaltyPointsRequest);

        double loyaltyPoints = 0;

        return CartSummaryModel.builder()
                .subTotal(subTotal)
                .taxTotal(taxTotal)
                .discountTotal(discountTotal)
                .grandTotal(grandTotal)
                .itemsCount(itemsCount)
                .loyaltyPointsEarned(loyaltyPoints)
                .build();
    }

    @Override
    public ApiResponse getCustomerDetails(Long customerId) {
//        CustomerEntity customerEntity = customerRepo.findCustomerWithGroupAndDeposits(customerId, new SecurityUtil().getAuthPosAccountId())
//                .orElseThrow(() -> new EntityNotFoundException("Customer not found"));
        CustomerEntity customerEntity = new CustomerEntity();
        return null;
    }

//    @Override
//    public ApiResponse calculateLoyaltyPoints(CalcLoyaltyPointsRequest request) {
//        RewardPointSettingEntity settingsFromDb = rewardPointSettingRepo.findFirstByOrderByIdAsc()
//                .orElseThrow(() -> new NoSuchElementException("Reward Point Setting not found"));
//
//        CustomerEntity customerFromDb = customerRepo.findById(request.getCustomerId())
//                .orElseThrow(() -> new EntityNotFoundException("Customer not found"));
//
//        double pointsEarned = 0;
//        double pointsValue = 0;
//
//        if (settingsFromDb != null && settingsFromDb.isActive()) {
//            if (request.getGrandTotal() >= settingsFromDb.getMinimumAmount()) {
//                pointsEarned = Math.floor(request.getGrandTotal() / settingsFromDb.getPerPointAmount());
//                pointsValue = pointsEarned * (settingsFromDb.getPointValue() != null ? settingsFromDb.getPointValue() : 1);
//            }
//        }
//
//        double totalPointsAfter = (customerFromDb.getLoyaltyPoints() != null ? customerFromDb.getLoyaltyPoints() : 0) + pointsEarned;
//
//        CalcLoyaltyPointsModel model = CalcLoyaltyPointsModel.builder()
//                .pointEarned(pointsEarned)
//                .pointsValue(pointsValue)
//                .totalPointsAfter(totalPointsAfter)
//                .build();
//
//        ApiResponse apiResponse = new ApiResponse();
//
//        apiResponse.setStatusCode("0");
//        apiResponse.setMessage("Loyalty points calculated successfully");
//        apiResponse.setData(model);
//
//        return apiResponse;
//    }

//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public ApiResponse processSales(ProcessSaleRequest processSaleRequest, Integer posAccountId, Integer userId) throws Exception {
//        ApiResponse apiResponse = new ApiResponse();
//        try {
//            Map<String, Object> finalTotals = calculateFinalTotals(processSaleRequest.getCartItems());
//
//            SalesEntity savedSaleEntity = createSaleRecord(processSaleRequest, finalTotals, posAccountId, userId);
//
//            createProductSalesRecords(savedSaleEntity.getId(), processSaleRequest.getCartItems(), posAccountId, processSaleRequest.getWarehouseId());
//
//            PaymentEntity savedPaymentEntity = createPaymentRecord(savedSaleEntity.getId(), userId, processSaleRequest, posAccountId, (Double) finalTotals.get("grandTotal"));
//
//            updateCustomerLoyalty(processSaleRequest.getCustomerId(), (Double) finalTotals.get("grandTotal"));
//
//            distributeProfitToAccounts(savedSaleEntity.getId(), (Double) finalTotals.get("grandTotal"), posAccountId);
//
//            ProcessedSaleModel saleModel = new ProcessedSaleModel();
//            saleModel.setSaleId(savedSaleEntity.getId());
//            saleModel.setReferenceNo(savedSaleEntity.getReferenceNo());
//            saleModel.setGrandTotal(savedSaleEntity.getGrandTotal());
//            saleModel.setPaidAmount(savedSaleEntity.getPaidAmount());
//            saleModel.setChange(savedPaymentEntity.getChange());
//            saleModel.setLoyaltyPointsEarned(getLoyaltyPointsEarned((Double) finalTotals.get("grandTotal")));
//
//            apiResponse.setStatusCode("0");
//            apiResponse.setMessage("Sale processed successfully");
//            apiResponse.setData(saleModel);
//
//            return apiResponse;
//        } catch(Exception e){
//            throw new Exception("Sale Processing failed: " + e.getMessage());
//        }
//    }

    private Map<String, Object> calculateFinalTotals(List<CartItemRequest> cartItems) {
        Integer totalQuantity = 0;
        Double totalPrice = 0.0;
        Double totalTax = 0.0;
        Double totalDiscount = 0.0;

        for (CartItemRequest item : cartItems) {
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

//    private SalesEntity createSaleRecord(ProcessSaleRequest processSaleRequest, Map<String, Object> finalTotals, Integer posAccountId, Integer userId){
//        SalesEntity salesEntity = new SalesEntity();
//
//        salesEntity.setReferenceNo(processSaleRequest.getReferenceNo());
//        salesEntity.setUserId(userId);
//        salesEntity.setCashRegisterId(getCurrentCashRegister(userId));
//        salesEntity.setCustomerId(processSaleRequest.getCustomerId());
//        salesEntity.setWarehouseId(processSaleRequest.getWarehouseId());
//        salesEntity.setBillerId(processSaleRequest.getBillerId());
//        salesEntity.setItem(processSaleRequest.getCartItems().size());
//        salesEntity.setTotalQuantity((BigDecimal) finalTotals.get("totalQuantity"));
//        salesEntity.setTotalPrice((BigDecimal) finalTotals.get("totalPrice"));
//        salesEntity.setTotalTax((BigDecimal) finalTotals.get("totalTax"));
//        salesEntity.setTotalDiscount((BigDecimal) finalTotals.get("totalDiscount"));
//        salesEntity.setGrandTotal((BigDecimal) finalTotals.get("grandTotal"));
//        salesEntity.setPaidAmount(BigDecimal.valueOf(processSaleRequest.getPaidAmount()));
//
//        //Payment status: 4 = Paid, 3 = Partial
//        salesEntity.setPaymentStatus(processSaleRequest.getPaidAmount() >= (Double) finalTotals.get("grandTotal") ? 4 : 3);
//
//        salesEntity.setSaleStatus(1);       //Completed
//        salesEntity.setCurrencyId(4);      //KES
//        salesEntity.setExchangeRate(BigDecimal.valueOf(1));
//        salesEntity.setPosAccountId(posAccountId);
//        salesEntity.setPaymentMethod(processSaleRequest.getPaymentMethod());
//
//        return salesRepo.save(salesEntity);
//
//    }

    private void createProductSalesRecords(Integer saleId, List<CartItemRequest> cartItems, Integer posAccountId, Integer warehouseId){
        for (CartItemRequest item: cartItems) {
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

        productEntity.setQuantity(BigDecimal.valueOf(productEntity.getQuantity().doubleValue() - quantity));
        productRepo.save(productEntity);
    }

//    private PaymentEntity createPaymentRecord(Integer saleId, Integer userId, ProcessSaleRequest processSaleRequest, Integer posAccountId, Double grandTotal){
//        PaymentEntity paymentEntity = new PaymentEntity();
//        paymentEntity.setPaymentReference("spr-"  + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")));
//        paymentEntity.setUserId(userId);
//        paymentEntity.setSaleId(saleId);
//        paymentEntity.setCashRegisterId(getCurrentCashRegister(userId));
//        paymentEntity.setAccountId(getPaymentAccount(processSaleRequest.getPaymentMethod()));
//        paymentEntity.setAmount(processSaleRequest.getPaidAmount());
//        paymentEntity.setChange(Math.max(0, processSaleRequest.getPaidAmount() - grandTotal));
//        paymentEntity.setPayingMethod(processSaleRequest.getPaymentMethod());
//        paymentEntity.setPosAccountId(posAccountId);
//
//        return paymentRepo.save(paymentEntity);
//    }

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
        List<AccountEntity> accountsFromDb = accountRepo.findByPosAccountIdAndPercentageNotNullAndPercentageGreaterThan(posAccountId, (double) 0);

        for(AccountEntity accountEntity: accountsFromDb){
            double balance = (grandTotal * accountEntity.getPercentage().doubleValue()) / 100;
            accountEntity.setBalance(BigDecimal.valueOf(balance));
            accountRepo.save(accountEntity);
        }
    }

}
