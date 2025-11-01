package com.example.uhai_pos_api.Helper;


import com.example.uhai_pos_api.Modules.PosAccount.Entity.PosAccountEntity;
import com.example.uhai_pos_api.Modules.PosAccount.Model.PosAccountModel;
import com.example.uhai_pos_api.Modules.Category.Entity.CategoryEntity;
import com.example.uhai_pos_api.Modules.Category.Model.CategoryModel;
import com.example.uhai_pos_api.Modules.CustomerType.Mapping.CustomerTypeMappingService;
import com.example.uhai_pos_api.Modules.HouseholdChild.Entity.HouseholdChildEntity;
import com.example.uhai_pos_api.Modules.Customer.Entity.CustomerEntity;
import com.example.uhai_pos_api.Modules.Customer.Model.CustomerModel;
import com.example.uhai_pos_api.Modules.HouseholdChild.Model.HouseholdChildModel;
import com.example.uhai_pos_api.Modules.HouseholdChild.Repository.HouseholdChildRepo;
import com.example.uhai_pos_api.Modules.Customer.Repository.CustomerRepo;
import com.example.uhai_pos_api.Modules.Product.Dto.ProductInt;
import com.example.uhai_pos_api.Modules.Product.Model.ProductModel;
import com.example.uhai_pos_api.Security.user.entity.UserEntity;
import com.example.uhai_pos_api.Security.user.model.UserModel;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class Utils {

    private final CustomerRepo customerRepo;
    private final HouseholdChildRepo householdChildRepo;
    private final CustomerTypeMappingService customerTypeMappingService;

    public String generateNextMemberNo(Integer posAccntId) {

        String latestMemberNo = customerRepo.findLatestMemberNo(posAccntId);

        int nextNumber = 1;
        if (latestMemberNo != null && latestMemberNo.matches("\\d+")) {
            nextNumber = Integer.parseInt(latestMemberNo) + 1;
        }

        // Format: 5-digit number with leading zeros (e.g., 00026)
        //return String.format("%05d", nextNumber);
        return null;
    }


    public  String toJson(Object obj) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.writeValueAsString(obj);
        } catch (Exception e) {
            return "Error converting to JSON: " + e.getMessage();
        }
    }

    public CustomerModel entityToModelMapper(CustomerEntity entity) {
        CustomerModel customerModel = new CustomerModel();
        try {
            customerModel.setCustomerType(entity.getCustomerType());
            customerModel.setId(entity.getId());
            customerModel.setFullName(entity.getName());
            customerModel.setEmail(entity.getEmail());
            customerModel.setPrimaryPhone(entity.getPhoneNumber());
            customerModel.setNationality(entity.getNationality());
            customerModel.setCountryOfOrigin(entity.getOrigin());
            customerModel.setNationalId(entity.getLocation());
            customerModel.setSubCounty(entity.getSubCounty());
            customerModel.setWard(entity.getWard());
            customerModel.setSubLocation(entity.getSublocation());
            customerModel.setVillage(entity.getVillage());
            customerModel.setNextOfKinName(entity.getNextOfKin());
            customerModel.setNextOfKinMobile(entity.getNextOfKinMobile());
            customerModel.setNextOfKinRelationship(entity.getNextOfKinRelationship());
            customerModel.setInpl(entity.getInpl());
            customerModel.setPosAccntId(entity.getPosAccntId());
            customerModel.setIsActive(entity.getIsActive());
            customerModel.setMemberNo(entity.getMemberNo());
            customerModel.setAgreeToTerms(entity.isAgreeToTerms());

            customerModel.setStudentId(entity.getCountry());
            customerModel.setUniversityName(entity.getCompanyName());
            customerModel.setAlternatePhone(entity.getTaxNo());
            customerModel.setCampus(entity.getCampus());
            customerModel.setYearOfStudy(entity.getYearOfStudy());
            customerModel.setProgramme(entity.getProgramme());

            customerModel.setKraPin(entity.getKraPin());
            customerModel.setVillageElderName(entity.getVillageElderName());
            customerModel.setVillageElderMobileNumber(entity.getVillageElderMobileNumber());
            customerModel.setAssistantChiefName(entity.getAssistantChiefName());
            customerModel.setAssistantChiefMobileNumber(entity.getAssistantChiefMobileNumber());
            customerModel.setVillageHealthPromoterName(entity.getVillageHealthPromoterName());
            customerModel.setVillageHealthPromoterMobileNumber(entity.getVillageHealthPromoterMobileNumber());
            customerModel.setPreferredSubLocationHospital(entity.getPreferredSubLocationHospital());

            List<HouseholdChildEntity> childEntities = householdChildRepo.findByCustomerEntity(entity);
            List<HouseholdChildModel> children = new ArrayList<>();
                
            for(HouseholdChildEntity childEntity: childEntities){
                children.add(entityToModelMapper(childEntity));
            }
                
            customerModel.setHouseholdChildren(children);

        } catch (Exception e) {
           System.out.println("Error on Customer entityToModelMapper " + e.getMessage());
        }
        return customerModel;
    }

    public PosAccountModel entityToModelMapper(PosAccountEntity entity) {
        PosAccountModel model = new PosAccountModel();
        try {

            model.setAccountEmail(entity.getAccountEmail());
            model.setAccountId(entity.getAccountId());
            model.setAccountLocation(entity.getAccountLocation());
            model.setAccountName(entity.getAccountName());
            model.setAccountPhoneNo(entity.getAccountPhoneNo());
            model.setAccountTypeId(entity.getPosAccountTypeId());

        } catch (Exception e) {
            System.out.println("Error on Account entityToModelMapper " + e.getMessage());
        }
        return model;
    }

    public HouseholdChildModel entityToModelMapper(HouseholdChildEntity entity) {
        HouseholdChildModel model = new HouseholdChildModel();
        try {
            model.setId(entity.getId());
            model.setDob(entity.getDob());
            model.setFullName(entity.getFullName());
            model.setGrade(entity.getGrade());
            model.setParentNationalId(entity.getCustomerEntity().getLocation());

        } catch (Exception e) {
            System.out.println("Error on Household Child entityToModelMapper " + e.getMessage());
        }
        return model;
    }

    public CategoryModel entityToModelMapper(CategoryEntity entity){
        CategoryModel model = new CategoryModel();
        try {
            model.setId(entity.getId());
            model.setName(entity.getName());
            model.setImage(entity.getImage());
            model.setParentId(entity.getParentId());
            model.setActive(entity.getActive());
            model.setWoocommerceCategoryId(entity.getWoocommerceCategoryId());
            model.setSyncDisable(entity.getSyncDisable());
            model.setAccountId(entity.getAccountId());
            model.setPosAccountId(entity.getPosAccountId());

        } catch (Exception e) {
            System.out.println("Error on Category entityToModelMapper " + e.getMessage());
        }
        return model;
    }

    public ProductModel entityToModelMapper(ProductInt entity){
        ProductModel model = new ProductModel();
        try {
            model.setId(entity.getId());
            model.setName(entity.getName());
            model.setImage(entity.getImage());
            model.setCode(entity.getCode());
            model.setIsVariant(entity.getIsVariant());

        } catch (Exception e) {
            System.out.println("Error on Product entityToModelMapper " + e.getMessage());
        }
        return model;
    }

    public UserModel entityToModelMapper(UserEntity entity){
        UserModel model = new UserModel();
        try {
            model.setId(entity.getId());
            model.setUsername(entity.getName());
            model.setEmail(entity.getEmail());
            model.setPhone(entity.getPhone());
            model.setCompanyName(entity.getCompanyName());
            model.setRoleId(entity.getRoleId());
            model.setPosAccountId(entity.getPosAccountId());
            model.setIsActive(entity.getIsActive());

        } catch (Exception e) {
            System.out.println("Error on User entityToModelMapper " + e.getMessage());
        }
        return model;
    }

}
