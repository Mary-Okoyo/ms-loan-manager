package com.example.uhai_pos_api.Customer.Service;

import com.example.uhai_pos_api.Customer.Dto.CustomerDto;
import com.example.uhai_pos_api.Customer.Dto.StudentDto;
import com.example.uhai_pos_api.Helper.ApiResponse;

public interface CustomerService {
    ApiResponse createOrUpdateCustomer(CustomerDto customerDto);

    ApiResponse getCustomerById(long id);

    ApiResponse deleteCustomerById(long id);

    ApiResponse getCustomerByPosAccntId(int posAccntId);

    ApiResponse searchCustomer(String nationalId,String memberNo);
}
