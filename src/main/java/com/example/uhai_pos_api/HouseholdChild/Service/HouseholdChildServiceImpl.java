package com.example.uhai_pos_api.HouseholdChild.Service;


import com.example.uhai_pos_api.Customer.Entity.CustomerEntity;
import com.example.uhai_pos_api.Customer.Repository.CustomerRepo;
import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Helper.Utils;
import com.example.uhai_pos_api.HouseholdChild.Dto.HouseholdChildDto;
import com.example.uhai_pos_api.HouseholdChild.Entity.HouseholdChildEntity;
import com.example.uhai_pos_api.HouseholdChild.Model.HouseholdChildModel;
import com.example.uhai_pos_api.HouseholdChild.Repository.HouseholdChildRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class HouseholdChildServiceImpl implements HouseholdChildService{

    private final HouseholdChildRepo householdChildRepo;
    private final CustomerRepo customerRepo;
    private final Utils utils;

    @Override
    public ApiResponse createChildren(List<HouseholdChildDto> children) {
         int saved = 0;

         ApiResponse apiResponse = new ApiResponse();

         List<HouseholdChildModel> models = new ArrayList<>();

         for (HouseholdChildDto childDto: children) {

             try {
                 Optional<CustomerEntity> customerOpt = customerRepo.getCustomerEntityByLocation(childDto.getParentNationalId());
                 if (customerOpt.isEmpty()) {
                     apiResponse.setStatusCode("1");
                     apiResponse.setMessage("Customer not found");
                     apiResponse.setData(null);
                 }else {
                     CustomerEntity customer = customerOpt.get();
                     HouseholdChildEntity child = new HouseholdChildEntity();

                     createOrUpdateChild(childDto, customer, child);

                     models.add(utils.entityToModelMapper(child));

                     saved++;
                 }
             } catch (Exception e) {
                 apiResponse.setStatusCode("1");
                 apiResponse.setMessage("Error when fetching customer " + e.getMessage());
                 apiResponse.setData(e);
             }

         }

         if(saved == children.size()) {
             apiResponse.setStatusCode("0");
             apiResponse.setMessage("Household children successfully saved");
             apiResponse.setData(models);
         }

         return apiResponse;
    }

    @Override
    public ApiResponse updateChild(Long id, HouseholdChildDto childDto) {
        ApiResponse apiResponse = new ApiResponse();

        Optional<HouseholdChildEntity> childOpt = householdChildRepo.findById(id);
        if (childOpt.isEmpty()) {
            apiResponse.setStatusCode("1");
            apiResponse.setMessage("Household child not found");
            apiResponse.setData(null);
        }else {
            Optional<CustomerEntity> customerOpt = customerRepo.getCustomerEntityByLocation(childDto.getParentNationalId());
            if (customerOpt.isEmpty()) {
                apiResponse.setStatusCode("1");
                apiResponse.setMessage("Customer not found");
                apiResponse.setData(null);
            }else {
                CustomerEntity customer = customerOpt.get();
                HouseholdChildEntity child = childOpt.get();

                createOrUpdateChild(childDto, customer, child);

                apiResponse.setStatusCode("1");
                apiResponse.setMessage("Household child updated successfully");
                apiResponse.setData(utils.entityToModelMapper(child));
            }

        }

        return apiResponse;
    }

    @Override
    public ApiResponse deleteChildren(Collection<Long> ids) {
        ApiResponse apiResponse = new ApiResponse();
        try {
            List<Long> existingIds = householdChildRepo.findByIdIn(ids).stream().map(HouseholdChildEntity::getId).toList();

            List<Long> missingIds = ids.stream()
                    .filter(id -> !existingIds.contains(id))
                    .toList();

            if (!existingIds.isEmpty()) {
                householdChildRepo.deleteByIdIn(existingIds);
            }

            if (missingIds.isEmpty()) {
                apiResponse.setStatusCode("0");
                apiResponse.setMessage("All household children deleted successfully.");
            } else if (!existingIds.isEmpty()) {
                apiResponse.setStatusCode("0");
                apiResponse.setMessage("Some children were deleted, but these IDs were not found: " + missingIds);
            } else {
                apiResponse.setStatusCode("1");
                apiResponse.setMessage("None of the provided IDs exist.");
            }

            apiResponse.setData(null);

        } catch (Exception e) {
            apiResponse.setStatusCode("1");
            apiResponse.setMessage("Error occurred: " + e.getMessage());
            apiResponse.setData(e.getMessage());
        }

        return apiResponse;
    }

    @Override
    public ApiResponse findByPosCode(Integer posCode) {
        ApiResponse apiResponse = new ApiResponse();
        List<HouseholdChildEntity> entities = householdChildRepo.findByPosAccntId(posCode);
        List<HouseholdChildModel> models = new ArrayList<>();

        for (HouseholdChildEntity entity: entities)
            models.add(utils.entityToModelMapper(entity));

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Household children fetched successfully by posAccountId");
        apiResponse.setData(models);
        return apiResponse;
    }

    @Override
    public ApiResponse searchByParentNationalId(String parentNationalId) {
        ApiResponse apiResponse = new ApiResponse();
        List<HouseholdChildEntity> entities = householdChildRepo.searchByCustomerEntity_Location(parentNationalId);
        List<HouseholdChildModel> models = new ArrayList<>();

        for (HouseholdChildEntity entity: entities)
            models.add(utils.entityToModelMapper(entity));

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Household children fetched successfully by Parent NationalId");
        apiResponse.setData(models);
        return apiResponse;
    }


    private void createOrUpdateChild(HouseholdChildDto childDto, CustomerEntity customer, HouseholdChildEntity child){
        child.setCustomerEntity(customer);
        child.setDob(childDto.getDob());
        child.setGrade(childDto.getGrade());
        child.setFullName(childDto.getFullName());
        child.setPosAccntId(customer.getPosAccntId());

        householdChildRepo.save(child);
    }

}
