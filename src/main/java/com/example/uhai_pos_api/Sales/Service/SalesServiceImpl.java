package com.example.uhai_pos_api.Sales.Service;


import com.example.uhai_pos_api.Sales.Dto.LoyaltyPoints;
import com.example.uhai_pos_api.Sales.Repository.SalesRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalesServiceImpl implements SalesService {

    @Value("${post-points-url}")
    String postPointsUrl;

    private final SalesRepo salesRepo;

    public void postPointsToLoyalty(){
       List<LoyaltyPoints> loyaltyPointsList = salesRepo.getUnPostedLoyaltyPoints();

       for(LoyaltyPoints loyaltyPoints: loyaltyPointsList){
          
       }
    }

}
