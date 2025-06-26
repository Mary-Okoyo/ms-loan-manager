package com.example.uhai_pos_api.Customer.Service;

import com.example.uhai_pos_api.Customer.Dto.CustomerDto;
import com.example.uhai_pos_api.Customer.Dto.StudentDto;
import com.example.uhai_pos_api.Customer.Dto.VillagerDto;
import com.example.uhai_pos_api.Customer.Entity.CustomerEntity;
import com.example.uhai_pos_api.Customer.Model.CustomerModel;
import com.example.uhai_pos_api.HouseholdChild.Repository.HouseholdChildRepo;
import com.example.uhai_pos_api.Customer.Repository.CustomerRepo;
import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Helper.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private HouseholdChildRepo householdChildRepo;

    @Autowired
    private Utils utils;

    @Override
    public ApiResponse createOrUpdateCustomer(CustomerDto dto) {
        System.out.println("Create/Update customer request: " + utils.toJson(dto));
        ApiResponse apiResponse = new ApiResponse();

        try {
            boolean isUpdate = dto.getId() != null;

            CustomerEntity entity = isUpdate
                    ? customerRepo.findById(dto.getId()).orElse(null)
                    : new CustomerEntity();

            if (isUpdate && entity == null) {
                apiResponse.setStatusCode("1");
                apiResponse.setMessage("Customer not found for update");
                apiResponse.setData(null);
                return apiResponse;
            }

//            if (!isUpdate || !dto.getNationalId().equals(entity.getLocation())
            if (!isUpdate) {
                if (customerRepo.existsByLocation(dto.getNationalId())) {
                    apiResponse.setStatusCode("1");
                    apiResponse.setMessage("National ID already exists");
                    return apiResponse;
                }
            }

//            if (!isUpdate || !dto.getEmail().equals(entity.getEmail())) {
            if (!isUpdate) {
                if (customerRepo.existsByEmail(dto.getEmail())) {
                    apiResponse.setStatusCode("1");
                    apiResponse.setMessage("Email already exists");
                    return apiResponse;
                }
            }

//            if(!posAccountTypeRepo.existsById(accountDto.getAccountTypeId())){
//                apiResponse.setStatusCode("1");
//                apiResponse.setMessage("Account Type Id does not exist");
//                apiResponse.setData(null);
//                return apiResponse;
//            }

            if(dto instanceof StudentDto studentDto) {
                // Check uniqueness only when creating or changing values
                if (!isUpdate || !studentDto.getStudentId().equals(entity.getCountry())) {
                    if (customerRepo.existsByCountry(studentDto.getStudentId())) {
                        apiResponse.setStatusCode("1");
                        apiResponse.setMessage("Student ID already exists");
                        return apiResponse;
                    }
                }

                entity.setStudentId(studentDto.getStudentId());
                entity.setCompanyName(studentDto.getUniversityName());
                entity.setAlternatePhone(studentDto.getAlternatePhone());
                entity.setCampus(studentDto.getCampus());
                entity.setYearOfStudy(studentDto.getYearOfStudy());
                entity.setProgramme(studentDto.getProgramme());

                entity.setCustomerType("student");
            }
            else if(dto instanceof VillagerDto villagerDto){
                entity.setKraPin(villagerDto.getKraPin());
                entity.setVillageElderName(villagerDto.getVillageElderName());
                entity.setVillageElderMobileNumber(villagerDto.getVillageElderMobileNumber());
                entity.setAssistantChiefName(villagerDto.getAssistantChiefName());
                entity.setAssistantChiefMobileNumber(villagerDto.getAssistantChiefMobileNumber());
                entity.setVillageHealthPromoterName(villagerDto.getVillageHealthPromoterName());
                entity.setVillageHealthPromoterMobileNumber(villagerDto.getVillageHealthPromoterMobileNumber());
                entity.setPreferredSubLocationHospital(villagerDto.getPreferredSubLocationHospital());

                entity.setCustomerType("villager");
            }
            else{
                System.out.println("Wrong customer type");
                apiResponse.setStatusCode("1");
                apiResponse.setMessage("Customer Type must be either student or villager");
                apiResponse.setData(null);
            }

            // Populate general customer fields
            entity.setName(dto.getFullName());
            entity.setEmail(dto.getEmail());
            entity.setPhoneNumber(dto.getPrimaryPhone());
            entity.setLocation(dto.getNationalId());
            entity.setOrigin(dto.getCountryOfOrigin());
            entity.setNationality(dto.getNationality());
            entity.setCountry(dto.getCountryOfOrigin());
            entity.setSubCounty(dto.getSubCounty());
            entity.setWard(dto.getWard());
            entity.setSublocation(dto.getSubLocation());
            entity.setVillage(dto.getVillage());
            entity.setNextOfKin(dto.getNextOfKinName());
            entity.setNextOfKinMobile(dto.getNextOfKinMobile());
            entity.setNextOfKinRelationship(dto.getNextOfKinRelationship());
            entity.setCustomerGroupId(1);
            entity.setIsActive(2);
            entity.setInpl(dto.getInpl());
            entity.setPosAccntId(dto.getPosAccntId());

            if (!isUpdate) {
                entity.setCreatedAt(LocalDateTime.now());
                entity.setMemberNo(utils.generateNextMemberNo(dto.getPosAccntId()));
            }else{
                entity.setUpdatedAt(LocalDateTime.now());
            }

            CustomerEntity savedEntity = customerRepo.save(entity);

            CustomerModel customerModel= utils.entityToModelMapper(savedEntity);

            System.out.println("Create/Update customer response: " + utils.toJson(savedEntity));

            apiResponse.setStatusCode("0");
            apiResponse.setMessage(isUpdate ? "Customer updated successfully" : "Customer created successfully");
            apiResponse.setData(customerModel);
        } catch (Exception e) {
            System.out.println("Create/Update customer error: " + e.getMessage());
            apiResponse.setStatusCode("1");
            apiResponse.setMessage("Error: " + e.getMessage());
            apiResponse.setData(null);
        }

        return apiResponse;
    }


    @Override
    public ApiResponse getCustomerById(long id) {
        ApiResponse apiResponse = new ApiResponse();
      try {
          Optional<CustomerEntity> customerEntity = customerRepo.findById(id);
          CustomerEntity entity=customerEntity.get();
          if (customerEntity.isEmpty()){
              apiResponse.setStatusCode("1");
              apiResponse.setMessage("customer not found");
              apiResponse.setData(null);
          }else {
              CustomerModel customerModel= utils.entityToModelMapper(entity);
              apiResponse.setStatusCode("0");
              apiResponse.setMessage("customer fetched successfully");
              apiResponse.setData(customerModel);
          }
      }catch (Exception e){
          apiResponse.setStatusCode("1");
          apiResponse.setMessage("error fetching customer" + e.getMessage());
          apiResponse.setData(null);
      }

        return apiResponse;
    }

    @Override
    public ApiResponse getCustomerByPosAccntId(int posAccntId) {
        ApiResponse apiResponse = new ApiResponse();
        List<CustomerEntity> customerEntityList = customerRepo.findCustomerEntitiesByPosAccntId(posAccntId);
        List<CustomerModel> customerModelList = new ArrayList<>();
        for (CustomerEntity entity : customerEntityList) {
            CustomerModel customerModel= utils.entityToModelMapper(entity);
            customerModelList.add(customerModel);
        }
        System.out.println("customerEntityList " + utils.toJson(customerModelList));
        apiResponse.setStatusCode("0");
        apiResponse.setMessage("customer fetched successfully by posAccountId");
        apiResponse.setData(customerModelList);
        return apiResponse;
    }

    @Override
    public ApiResponse deleteCustomerById(long id) {
        ApiResponse apiResponse = new ApiResponse();
     try{
         CustomerEntity customerEntity=customerRepo.findById(id).get();
         if (customerEntity==null){
             apiResponse.setStatusCode("1");
             apiResponse.setMessage("Customer not found");
             apiResponse.setData(null);
         }else {
             customerRepo.deleteById(id);
             apiResponse.setStatusCode("0");
             apiResponse.setMessage("Customer deleted successfully");
             apiResponse.setData(null);
         }
     }catch (Exception e){
         apiResponse.setStatusCode("1");
         apiResponse.setMessage("error occurred "+e.getMessage());
         apiResponse.setData(e.getMessage());
     }
       return apiResponse;
    }

    @Override
    public ApiResponse searchCustomer(String nationalId, String memberNo) {
        ApiResponse apiResponse = new ApiResponse();
        try {
            Optional<CustomerEntity> customerOpt = customerRepo.getCustomerEntityByLocationOrMemberNo(nationalId, memberNo);
            if ((nationalId == null || nationalId.isEmpty()) && (memberNo == null || memberNo.isEmpty())) {
                apiResponse.setStatusCode("1");
                apiResponse.setMessage("search parameter cannot be empty");
                apiResponse.setData(null);
            } else if (customerOpt.isEmpty()) {
                apiResponse.setStatusCode("1");
                apiResponse.setMessage("customer not found");
                apiResponse.setData(null);
            } else {
                CustomerEntity entity = customerOpt.get();
                CustomerModel customerModel= utils.entityToModelMapper(entity);
                apiResponse.setStatusCode("0");
                apiResponse.setMessage("customer fetched successfully");
                apiResponse.setData(customerModel);
            }
        } catch (Exception e) {
            apiResponse.setStatusCode("1");
            apiResponse.setMessage("error when fetching customer " + e.getMessage());
            apiResponse.setData(e);
        }
        return apiResponse;
    }
}
