package com.example.uhai_pos_api.Customer.Service;

import com.example.uhai_pos_api.AccountType.Repository.PosAccountTypeRepo;
import com.example.uhai_pos_api.Customer.Dto.CustomerDto;
import com.example.uhai_pos_api.Customer.Dto.StudentDto;
import com.example.uhai_pos_api.Customer.Dto.VillagerDto;
import com.example.uhai_pos_api.Customer.Entity.CustomerEntity;
import com.example.uhai_pos_api.Customer.Model.CustomerModel;
import com.example.uhai_pos_api.Customer.Repository.CustomerRepo;
import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Helper.Utils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepo customerRepo;
    private final PosAccountTypeRepo posAccountTypeRepo;
    private final Utils utils;

    @Override
    public ApiResponse createOrUpdateCustomer(CustomerDto dto) {
        System.out.println("Create/Update customer request: " + utils.toJson(dto));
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

            if(!posAccountTypeRepo.existsById(dto.getPosAccntId())){
                throw new EntityNotFoundException("Account Type Id does not exist");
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

            CustomerModel customerModel= utils.entityToModelMapper(savedEntity);

            apiResponse.setStatusCode("0");
            apiResponse.setMessage(isUpdate ? "Customer updated successfully" : "Customer created successfully");
            apiResponse.setData(customerModel);

        return apiResponse;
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
