package com.example.uhai_pos_api.Modules.Customer.Service;

import com.example.uhai_pos_api.Modules.Account.Repository.AccountEntityRepo;
import com.example.uhai_pos_api.Modules.Customer.Api.LoyaltyCustomerDto;
import com.example.uhai_pos_api.Modules.Customer.Dto.CustomerDto;
import com.example.uhai_pos_api.Modules.Customer.Model.CustomerModel;
import com.example.uhai_pos_api.Modules.Customer.Repository.CustomerRepo;
import com.example.uhai_pos_api.Modules.Customer.Dto.StudentDto;
import com.example.uhai_pos_api.Modules.Customer.Dto.VillagerDto;
import com.example.uhai_pos_api.Modules.Customer.Entity.CustomerEntity;
import com.example.uhai_pos_api.Modules.CustomerType.Mapping.CustomerTypeMappingService;
import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Helper.Utils;
import com.example.uhai_pos_api.Common.Status;
import com.example.uhai_pos_api.Api.Dto.ApiLoyaltyResponse;
import com.example.uhai_pos_api.Api.HttpService;
import com.example.uhai_pos_api.Api.RequestHeaders;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.logging.Logger;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    @Value("${create-customer-to-loyalty-url}")
    String createCustomerToLoyaltyUrl;

    private final CustomerRepo customerRepo;
    private final AccountEntityRepo accountEntityRepo;
    private final CustomerTypeMappingService customerTypeMappingService;
    private final Utils utils;
    private final HttpService httpService;
    private final ObjectMapper objectMapper;
    Logger logger = Logger.getLogger(CustomerServiceImpl.class.getName());

    @Override
    public ApiResponse createOrUpdateCustomer(CustomerDto dto) {
            logger.info("Create/Update customer request: " + utils.toJson(dto));

            ApiResponse apiResponse = new ApiResponse();

            boolean isUpdate = dto.getId() != null;

            CustomerEntity entity = isUpdate
                    ? customerRepo.findById(dto.getId()).orElse(null)
                    : new CustomerEntity();

            if (isUpdate && entity == null) {
                throw new EntityNotFoundException("Customer not found for update");
            }

            if (
                    (!isUpdate && customerRepo.existsByLocation(dto.getNationalId())) ||
                        (isUpdate && customerRepo.existsByLocationAndIdNot(dto.getNationalId(), dto.getId()))
            ) {
                throw new DataIntegrityViolationException("National ID already exists");
            }

            if (
                    (!isUpdate && customerRepo.existsByEmail(dto.getEmail())) ||
                         (isUpdate && customerRepo.existsByEmailAndIdNot(dto.getEmail(), dto.getId()))
            ) {
                 throw new DataIntegrityViolationException("Email already exists");
            }

            if(!accountEntityRepo.existsByAccountId(dto.getPosAccntId())){
                throw new EntityNotFoundException("Pos Account does not exist");
            }

            if(dto instanceof StudentDto studentDto) {

                if (
                        (!isUpdate && customerRepo.existsByStudentId(studentDto.getStudentId())) ||
                                (isUpdate && customerRepo.existsByStudentIdAndIdNot(studentDto.getStudentId(), dto.getId()))
                ) {
                    throw new DataIntegrityViolationException("Student Id already exists");
                }

                entity.setStudentId(studentDto.getStudentId());
                entity.setCompanyName(studentDto.getUniversityName());
                entity.setAlternatePhone(studentDto.getAlternatePhone());
                entity.setCampus(studentDto.getCampus());
                entity.setYearOfStudy(studentDto.getYearOfStudy());
                entity.setProgramme(studentDto.getProgramme());

            }
            else if(dto instanceof VillagerDto villagerDto){
                if (
                        (!isUpdate && customerRepo.existsByKraPin(villagerDto.getKraPin())) ||
                                (isUpdate && customerRepo.existsByKraPinAndIdNot(villagerDto.getKraPin(), dto.getId()))
                ) {
                    throw new DataIntegrityViolationException("Kra Pin already exists");
                }

                entity.setKraPin(villagerDto.getKraPin());
                entity.setVillageElderName(villagerDto.getVillageElderName());
                entity.setVillageElderMobileNumber(villagerDto.getVillageElderMobileNumber());
                entity.setAssistantChiefName(villagerDto.getAssistantChiefName());
                entity.setAssistantChiefMobileNumber(villagerDto.getAssistantChiefMobileNumber());
                entity.setVillageHealthPromoterName(villagerDto.getVillageHealthPromoterName());
                entity.setVillageHealthPromoterMobileNumber(villagerDto.getVillageHealthPromoterMobileNumber());
                entity.setPreferredSubLocationHospital(villagerDto.getPreferredSubLocationHospital());

            }

            // Populate general customer fields
            entity.setCustomerType(dto.getCustomerType());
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
            entity.setAgreeToTerms(dto.isAgreeToTerms());

            if (!isUpdate) {
                entity.setCreatedAt(LocalDateTime.now());
                entity.setMemberNo(utils.generateNextMemberNo(dto.getPosAccntId()));
            }else{
                entity.setUpdatedAt(LocalDateTime.now());
            }

            CustomerEntity savedEntity = customerRepo.save(entity);

            if(!isUpdate) {

                try {
                    LoyaltyCustomerDto loyaltyCustomerDto = getLoyaltyCustomerDto(savedEntity);

                    logger.info("STARTING Create-Customer-to-Loyalty Service.............");

                    String response = httpService.sendRequest(
                            createCustomerToLoyaltyUrl,
                            HttpMethod.POST,
                            RequestHeaders.loyalty,
                            loyaltyCustomerDto,
                            String.class
                    ).block();

                    ApiLoyaltyResponse apiLoyaltyResponse = objectMapper.readValue(response, ApiLoyaltyResponse.class);

                    if (apiLoyaltyResponse.getCode() == 200) {
                        savedEntity.setPosted(true);
                        customerRepo.save(savedEntity);

                        logger.info("ENDING Customer successfully integrated to Loyalty Service.");
                    } else {
                        logger.info("ENDING Loyalty service returned failure. Code: " + apiLoyaltyResponse.getCode() + " , Message: " + apiLoyaltyResponse.getMessage());
                    }

                }
                catch (Exception e) {
                    logger.info("ENDING Loyalty service failed, but customer is saved. Skipping loyalty post. Error: " + e.getMessage());
                }
                finally {
                    CustomerModel customerModel = utils.entityToModelMapper(savedEntity);

                    apiResponse.setStatusCode("0");
                    apiResponse.setMessage("Customer created successfully");
                    apiResponse.setData(customerModel);
                }

            }else {
                CustomerModel customerModel = utils.entityToModelMapper(savedEntity);

                apiResponse.setStatusCode("0");
                apiResponse.setMessage("Customer updated successfully");
                apiResponse.setData(customerModel);
            }

            return apiResponse;
    }

    private LoyaltyCustomerDto getLoyaltyCustomerDto(CustomerEntity savedEntity) {
        LoyaltyCustomerDto loyaltyCustomerDto = new LoyaltyCustomerDto();

        loyaltyCustomerDto.setPosAccntId(Long.valueOf(savedEntity.getPosAccntId()));
        loyaltyCustomerDto.setFullName(savedEntity.getName());
        loyaltyCustomerDto.setEmail(savedEntity.getEmail());
        loyaltyCustomerDto.setPrimaryPhone(savedEntity.getPhoneNumber());
        loyaltyCustomerDto.setAlternatePhone(savedEntity.getAlternatePhone());
        loyaltyCustomerDto.setUniversityCode(1);
        loyaltyCustomerDto.setCampusCode(1);
        loyaltyCustomerDto.setProgramme(savedEntity.getProgramme());
        loyaltyCustomerDto.setNationalId(savedEntity.getLocation());
        loyaltyCustomerDto.setNextOfKinName(savedEntity.getNextOfKin());
        loyaltyCustomerDto.setNextOfKinMobile(savedEntity.getNextOfKinMobile());
        loyaltyCustomerDto.setNextOfKinRelationship(savedEntity.getNextOfKinRelationship());
        loyaltyCustomerDto.setInpl(Long.valueOf(savedEntity.getInpl()));
        loyaltyCustomerDto.setCustomerStatus(Status.ACTIVE);
        loyaltyCustomerDto.setCountryCode(1);
        loyaltyCustomerDto.setCountyCode(1);
        loyaltyCustomerDto.setConstituencyCode(1);
        loyaltyCustomerDto.setWardCode(1);
        loyaltyCustomerDto.setLocationCode(1);
        loyaltyCustomerDto.setSubLocationCode(1);
        loyaltyCustomerDto.setVillageCode(1);
        loyaltyCustomerDto.setMemberNo(savedEntity.getMemberNo());

        int posAccountType = customerTypeMappingService.getPosAccountTypeId(savedEntity.getCustomerType());

        switch(posAccountType){
            case 1:
                loyaltyCustomerDto.setStudentId(savedEntity.getStudentId());
                loyaltyCustomerDto.setYearOfStudy(savedEntity.getYearOfStudy());
                break;
            case 2:
                loyaltyCustomerDto.setStudentId("0");
                loyaltyCustomerDto.setYearOfStudy(0);
                break;
        }

        return loyaltyCustomerDto;
    }

    @Override
    public ApiResponse getCustomerById(long id) {
        ApiResponse apiResponse = new ApiResponse();

          Optional<CustomerEntity> customerEntity = Optional.ofNullable(customerRepo.findById(id)
                  .orElseThrow(() -> new NoSuchElementException("Customer not found")));

          CustomerEntity entity=customerEntity.get();

          CustomerModel customerModel= utils.entityToModelMapper(entity);
          apiResponse.setStatusCode("0");
          apiResponse.setMessage("customer fetched successfully");
          apiResponse.setData(customerModel);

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

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("customer fetched successfully by posAccountId");
        apiResponse.setData(customerModelList);

        return apiResponse;
    }

    @Override
    public ApiResponse deleteCustomerById(long id) {
         ApiResponse apiResponse = new ApiResponse();

         customerRepo.findById(id)
                 .orElseThrow(() -> new NoSuchElementException("Customer not found"));

         customerRepo.deleteById(id);

         apiResponse.setStatusCode("0");
         apiResponse.setMessage("Customer deleted successfully");
         apiResponse.setData(null);

         return apiResponse;
    }

    @Override
    public ApiResponse searchCustomer(String nationalId, String memberNo) {
        ApiResponse apiResponse = new ApiResponse();

            Optional<CustomerEntity> customerOpt = Optional.ofNullable(customerRepo.getCustomerEntityByLocationOrMemberNo(nationalId, memberNo)
                    .orElseThrow(() -> new NoSuchElementException("Customer not found")));

                CustomerEntity entity = customerOpt.get();
                CustomerModel customerModel= utils.entityToModelMapper(entity);

                apiResponse.setStatusCode("0");
                apiResponse.setMessage("customer fetched successfully");
                apiResponse.setData(customerModel);

        return apiResponse;
    }
}
