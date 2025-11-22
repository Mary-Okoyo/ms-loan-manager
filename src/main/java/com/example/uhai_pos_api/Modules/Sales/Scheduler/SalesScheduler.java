package com.example.uhai_pos_api.Sales.Scheduler;

import com.example.uhai_pos_api.Modules.Account.Entity.AccountEntity;
import com.example.uhai_pos_api.Modules.Account.Repository.AccountEntityRepo;
import com.example.uhai_pos_api.Modules.Customer.Entity.CustomerEntity;
import com.example.uhai_pos_api.Modules.Customer.Repository.CustomerRepo;
import com.example.uhai_pos_api.Modules.Sales.Service.SalesServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.List;
import java.util.logging.Logger;

@Configuration
@EnableScheduling
@RequiredArgsConstructor
public class SalesScheduler {

    // private final SalesService salesService;

    private final CustomerRepo customerRepo;
    private final AccountEntityRepo accountEntityRepo;
    Logger logger = Logger.getLogger(SalesServiceImpl.class.getName());

    // @Scheduled(cron = "0 0 */3 * * *")
    // @Scheduled(fixedDelay = 20000)
    //public void runPostPointsToLoyalty(){
    //salesService.postPointsToLoyalty();
    //}
    @Scheduled(initialDelay = 60_000, fixedRate = 300_000)
    public void runUpdateMemberNumbers() {

        List<AccountEntity> accountEntityList=accountEntityRepo.findAll();
        logger.info("accountEntityList.size() = " + accountEntityList.size());
        for (AccountEntity accountEntity : accountEntityList) {
            List<CustomerEntity> customerEntities = customerRepo.findCustomerEntitiesByPosAccntIdAndMemberNoIsNull(accountEntity.getAccountId());

            logger.info("customerEntities.size() = " + customerEntities.size());

            for (CustomerEntity ce : customerEntities) {
                int nextMemberNo;
                String lastMemberNo = customerRepo.findLatestMemberNo(accountEntity.getAccountId());
                if (lastMemberNo == null) {
                    // no member exists yet → start at 1
                    nextMemberNo = 1;
                } else {
                    nextMemberNo = Integer.parseInt(lastMemberNo) + 1;
                }
                ce.setMemberNo(String.valueOf(nextMemberNo));

                customerRepo.save(ce);

                logger.info("ID: " + ce.getId() + "; Name: " + ce.getName() + "; MemberNo: " + ce.getMemberNo());
            }

            logger.info("End of Update MemberNo Scheduler");
        }
        logger.info("End of Update pos accounts Scheduler");
    }
}
