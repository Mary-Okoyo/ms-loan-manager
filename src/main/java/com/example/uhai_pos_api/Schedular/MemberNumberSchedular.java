package com.example.uhai_pos_api.Schedular;

import com.example.uhai_pos_api.Helper.Utils;
import com.example.uhai_pos_api.Modules.Customer.Entity.CustomerEntity;
import com.example.uhai_pos_api.Modules.Customer.Repository.CustomerRepo;
import com.example.uhai_pos_api.Modules.PosAccount.Entity.PosAccountEntity;
import com.example.uhai_pos_api.Modules.PosAccount.Repository.PosAccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberNumberSchedular {
    @Autowired
    private PosAccountRepo posAccountRepo;
    @Autowired
    private CustomerRepo customerRepo;

    @Scheduled(fixedRate = 300000)
    public void scheduledGenerateMemberNo() {
        generateMemberNo();
    }

    private String getNextMemberNo(String latestMemberNo) {
        if (latestMemberNo == null) {
            return "0001";  // first number
        }

        int num = Integer.parseInt(latestMemberNo);
        int next = num + 1;

        return String.format("%04d", next); // ensures 4 digits padded with 0
    }

    public void generateMemberNo() {

        List<PosAccountEntity> posAccountEntityList = posAccountRepo.findAll();

        for (PosAccountEntity posAccountEntity : posAccountEntityList) {

            List<CustomerEntity> customerEntityList =
                    customerRepo.findCustomerEntitiesByPosAccntIdAndMemberNoIsNull(
                            posAccountEntity.getAccountId()
                    );

            for (CustomerEntity customerEntity : customerEntityList) {

                // fetch latest number
                String latestMemberNo = customerRepo.findLatestMemberNo(customerEntity.getPosAccntId());
                System.out.println("pos id : "+customerEntity.getPosAccntId()+" latestMemberNo : " + latestMemberNo);
                // generate next
                String nextMemberNo = getNextMemberNo(latestMemberNo);
                System.out.println("customer id : "+customerEntity.getId()+" nextMemberNo : " + nextMemberNo);

                customerEntity.setMemberNo(nextMemberNo);

                customerRepo.save(customerEntity);
            }
        }
    }
}
