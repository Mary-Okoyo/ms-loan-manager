package com.example.uhai_pos_api.Modules.CustomerType.Mapping;


import org.apache.commons.lang3.tuple.Pair;
import com.example.uhai_pos_api.Modules.Customer.Dto.StudentDto;
import com.example.uhai_pos_api.Modules.Customer.Dto.VillagerDto;
import com.example.uhai_pos_api.Modules.CustomerType.Entity.CustomerTypeEntity;
import com.example.uhai_pos_api.Modules.CustomerType.Repository.CustomerTypeRepo;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

@Service
@RequiredArgsConstructor
public class CustomerTypeMappingService {

    private final ObjectMapper objectMapper;
    private final CustomerTypeRepo customerTypeRepo;

    // One Map: Key = customerTypeName, Value = (posAccountType, DTO class)
    private final Map<String, Pair<Integer, Class<?>>> customerTypeMap = new HashMap<>();

    private final Logger logger = Logger.getLogger(CustomerTypeMappingService.class.getName());

    @PostConstruct
    public void initializeCustomerTypeMapping() {
        for (CustomerTypeEntity entity : customerTypeRepo.findAll()) {
            if (entity.getPosAccountType() == 1) {
                customerTypeMap.put(entity.getName(), Pair.of(entity.getPosAccountType(), StudentDto.class));
            } else if (entity.getPosAccountType() == 2) {
                customerTypeMap.put(entity.getName(), Pair.of(entity.getPosAccountType(), VillagerDto.class));
            }
        }

        logger.info("Customer Type Map: " + customerTypeMap);
    }

    /**
     * Converts JSON payload to the correct DTO based on customerType
     */
    public Object mapJsonToDto(String customerType, String json) throws Exception {
        Pair<Integer, Class<?>> pair = customerTypeMap.get(customerType);
        if (pair == null) {
            throw new IllegalArgumentException("Unknown customer type: " + customerType);
        }
        return objectMapper.readValue(json, pair.getRight()); // Deserialize into correct DTO
    }

    /**
     * Retrieves the pos account type for a given customer type name
     */
    public Integer getPosAccountTypeId(String name) {
        Pair<Integer, Class<?>> pair = customerTypeMap.get(name);
        return (pair != null) ? pair.getLeft() : null;
    }

}
