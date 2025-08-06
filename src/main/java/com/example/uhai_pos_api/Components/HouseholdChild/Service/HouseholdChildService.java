package com.example.uhai_pos_api.Components.HouseholdChild.Service;


import com.example.uhai_pos_api.Components.HouseholdChild.Dto.HouseholdChildDto;
import com.example.uhai_pos_api.Helper.ApiResponse;

import java.util.Collection;
import java.util.List;

public interface HouseholdChildService {
    ApiResponse createChildren(List<HouseholdChildDto> children);

    ApiResponse updateChild(Long id, HouseholdChildDto child);

    ApiResponse deleteChildren(Collection<Long> ids);

    ApiResponse findByPosCode(Integer posCode);

    ApiResponse searchByParentNationalId(String parentNationalId);
}
