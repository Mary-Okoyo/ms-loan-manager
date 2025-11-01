package com.example.uhai_pos_api.Modules.HouseholdChild.Service;


import com.example.uhai_pos_api.Modules.Customer.Entity.CustomerEntity;
import com.example.uhai_pos_api.Modules.Customer.Repository.CustomerRepo;
import com.example.uhai_pos_api.Modules.HouseholdChild.Entity.HouseholdChildEntity;
import com.example.uhai_pos_api.Modules.HouseholdChild.Model.HouseholdChildModel;
import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Helper.Utils;
import com.example.uhai_pos_api.Modules.HouseholdChild.Dto.HouseholdChildDto;
import com.example.uhai_pos_api.Modules.HouseholdChild.Repository.HouseholdChildRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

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


                 Optional<CustomerEntity> customerOpt = Optional.ofNullable(customerRepo.getCustomerEntityByLocation(childDto.getParentNationalId())
                         .orElseThrow(() -> new EntityNotFoundException("Customer not found")));

                 CustomerEntity customer = customerOpt.get();
                 HouseholdChildEntity child = new HouseholdChildEntity();

                 createOrUpdateChild(childDto, customer, child);

                 models.add(utils.entityToModelMapper(child));

                 saved++;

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

        Optional<HouseholdChildEntity> childOpt = Optional.ofNullable(householdChildRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Household child not found")));

        Optional<CustomerEntity> customerOpt = Optional.ofNullable(customerRepo.getCustomerEntityByLocation(childDto.getParentNationalId())
                .orElseThrow(() -> new NoSuchElementException("Customer not found")));

        CustomerEntity customer = customerOpt.get();
        HouseholdChildEntity child = childOpt.get();

        createOrUpdateChild(childDto, customer, child);

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Household child updated successfully");
        apiResponse.setData(utils.entityToModelMapper(child));


        return apiResponse;
    }

    @Override
    public ApiResponse deleteChildren(Collection<Long> ids) {
            ApiResponse apiResponse = new ApiResponse();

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
                throw new NoSuchElementException("None of the provided IDs exist.");
            }

            apiResponse.setData(null);

            return apiResponse;
    }

    @Override
    public ApiResponse findByPosCode(Integer posCode) {
        ApiResponse apiResponse = new ApiResponse();
        List<HouseholdChildEntity> entities = householdChildRepo.findByPosAccntId(posCode);

        if(entities.isEmpty())
            throw new NoSuchElementException("Household children not found under Pos Code " + posCode);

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

        if(entities.isEmpty())
            throw new NoSuchElementException("Household children not found under National Id " + parentNationalId);

        List<HouseholdChildModel> models = new ArrayList<>();

        for (HouseholdChildEntity entity: entities)
            models.add(utils.entityToModelMapper(entity));

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("Household children fetched successfully by Parent National Id");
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
