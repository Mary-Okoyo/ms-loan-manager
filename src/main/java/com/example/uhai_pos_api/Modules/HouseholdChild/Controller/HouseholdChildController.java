package com.example.uhai_pos_api.Modules.HouseholdChild.Controller;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Modules.HouseholdChild.Dto.HouseholdChildDto;
import com.example.uhai_pos_api.Modules.HouseholdChild.Service.HouseholdChildService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Collection;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api/v1/household-children")
public class HouseholdChildController {

    @Autowired
    private HouseholdChildService householdChildService;

    @PostMapping("create")
    public ApiResponse createHouseholdChildren(@Valid @RequestBody List<HouseholdChildDto> children) {
        return householdChildService.createChildren(children);
    }

    @PutMapping("update/{id}")
    public ApiResponse updateHouseholdChild(@PathVariable Long id, @Valid @RequestBody HouseholdChildDto child) {
        return householdChildService.updateChild(id, child);
    }

    @PatchMapping("bulk-delete")
    public ApiResponse deleteHouseholdChildren(@Valid @RequestBody Collection<Long> ids) {
        return householdChildService.deleteChildren(ids);
    }

    @GetMapping("by-pos-account-id/{posAccountId}")
    public ApiResponse findHouseholdChildrenByPosCode(@PathVariable Integer posAccountId) {
        return householdChildService.findByPosCode(posAccountId);
    }

    @GetMapping("by-parent-national-id/{parentNationalId}")
    public ApiResponse searchHouseholdChildrenByParentNationalId(@PathVariable String parentNationalId) {
        return householdChildService.searchByParentNationalId(parentNationalId);
    }

}
