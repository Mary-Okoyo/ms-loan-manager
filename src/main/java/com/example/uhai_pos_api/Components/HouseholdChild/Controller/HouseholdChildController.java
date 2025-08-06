package com.example.uhai_pos_api.Components.HouseholdChild.Controller;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Components.HouseholdChild.Dto.HouseholdChildDto;
import com.example.uhai_pos_api.Components.HouseholdChild.Service.HouseholdChildService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Collection;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/pos/householdChild")
public class HouseholdChildController {

    @Autowired
    private HouseholdChildService householdChildService;

    @PostMapping("/create")
    public ApiResponse createHouseholdChildren(@Valid @RequestBody List<HouseholdChildDto> children) {
        return householdChildService.createChildren(children);
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateHouseholdChild(@PathVariable Long id, @Valid @RequestBody HouseholdChildDto child) {
        return householdChildService.updateChild(id, child);
    }

    @DeleteMapping("/delete")
    public ApiResponse deleteHouseholdChildren(@Valid @RequestBody Collection<Long> ids) {
        return householdChildService.deleteChildren(ids);
    }

    @GetMapping("/findByPosCode/{posCode}")
    public ApiResponse findHouseholdChildrenByPosCode(@PathVariable Integer posCode) {
        return householdChildService.findByPosCode(posCode);
    }

    @GetMapping("/searchByParentNationalId")
    public ApiResponse searchHouseholdChildrenByParentNationalId(@RequestParam String parentNationalId) {
        return householdChildService.searchByParentNationalId(parentNationalId);
    }

}
