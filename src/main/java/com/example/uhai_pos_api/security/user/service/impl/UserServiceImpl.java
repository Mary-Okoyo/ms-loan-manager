package com.example.uhai_pos_api.Security.user.service.impl;


import com.example.uhai_pos_api.Helper.ApiResponse;
import com.example.uhai_pos_api.Helper.Utils;
import com.example.uhai_pos_api.Security.auth.dto.AuthenticationRequest;
import com.example.uhai_pos_api.Security.auth.dto.AuthenticationResponse;
import com.example.uhai_pos_api.Security.auth.dto.RegisterRequest;
import com.example.uhai_pos_api.Security.user.entity.UserEntity;
import com.example.uhai_pos_api.Security.user.model.UserModel;
import com.example.uhai_pos_api.Security.user.repository.UserRepository;
import com.example.uhai_pos_api.Security.user.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final Utils utils;

    @Override
    public ApiResponse activate(Integer id) {
        UserEntity entity = userRepository.findById(Long.valueOf(id))
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        entity.setIsActive(1);
        entity.setUpdatedAt(LocalDateTime.now());
        userRepository.save(entity);

        ApiResponse apiResponse = new ApiResponse();

        apiResponse.setStatusCode("0");
        apiResponse.setMessage("User activated successfully");

        return apiResponse;
    }

    @Override
    public ApiResponse fetchUsers(int posAccountId) {
        ApiResponse apiResponse = new ApiResponse();

        List<UserEntity> userEntityList = userRepository.searchByPosAccountId(posAccountId);
        List<UserModel> userModelList = new ArrayList<>();

        if(!userEntityList.isEmpty()){
            for(UserEntity entity: userEntityList){
                UserModel model = utils.entityToModelMapper(entity);
                userModelList.add(model);
            }

            apiResponse.setStatusCode("0");
            apiResponse.setMessage("Users fetched successfully by Pos Account");
            apiResponse.setData(userModelList);
        }else{
            throw new EntityNotFoundException("Users not found for Pos Account");
        }

        return apiResponse;
    }

}
