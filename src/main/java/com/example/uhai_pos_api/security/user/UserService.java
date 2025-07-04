//package com.example.uhai_pos_api.security.user;
//
//import com.example.uhai_pos_api.common.Acknowledgement;
//import com.example.uhai_pos_api.common.dto.ApiResponse;
//import com.example.uhai_pos_api.security.user.dto.UpdateUser;
//import com.example.uhai_pos_api.security.user.model.User;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import java.security.Principal;
//
//public interface UserService {
//    void changePassword(ChangePasswordRequest request, Principal connectedUser);
//
//    Page<User> findAll(Pageable pageable);
//
//    User findByUserCode(Integer userCode);
//
//    ApiResponse<Void> updateRegister(Integer userId, UpdateUser request);
//
//    Acknowledgement deleteUser(Integer usercode);
//
//    Acknowledgement deactivateUser(Integer userCode);
//}
