//package com.example.uhai_pos_api.security.user.controller;
//
//
//import com.example.uhai_pos_api.common.Acknowledgement;
//import com.example.uhai_pos_api.common.dto.ApiResponse;
//import com.example.uhai_pos_api.security.user.ChangePasswordRequest;
//import com.example.uhai_pos_api.security.user.UserService;
//import com.example.uhai_pos_api.security.user.dto.UpdateUser;
//import com.example.uhai_pos_api.security.user.model.User;
//import lombok.RequiredArgsConstructor;
//import org.springdoc.core.annotations.ParameterObject;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//import java.security.Principal;
//
//@RestController
//@RequestMapping("/api/v1/users")
//@RequiredArgsConstructor
//public class UserController {
//    private final UserService service;
//
//    @PatchMapping("/change-password")
//    @PreAuthorize("isAuthenticated()")
//    public ResponseEntity<?> changePassword(@RequestBody ChangePasswordRequest request, Principal connectedUser) {
//        service.changePassword(request, connectedUser);
//        return ResponseEntity.ok().build();
//    }
//
//    @GetMapping("getAll")
//    public ResponseEntity<Page<User>> getAllUsers(@ParameterObject Pageable pageable) {
//        return ResponseEntity.ok(service.findAll(pageable));
//    }
//
//    @GetMapping("/{usercode}")
//    public ResponseEntity<User> getUserByUserCode(@PathVariable Integer usercode) {
//        return ResponseEntity.ok(service.findByUserCode(usercode));
//    }
//
//    @DeleteMapping("/{usercode}")
//    public ResponseEntity<Acknowledgement> deleteUser(@PathVariable Integer usercode) {
//        return ResponseEntity.ok(service.deleteUser(usercode));
//    }
//
//    @PutMapping("update/{userCode}")
//    public ResponseEntity<ApiResponse<Void>> updateUser(
//            @PathVariable Integer userCode,
//            @RequestBody UpdateUser request
//    ) {
//        ApiResponse<Void> response = service.updateRegister(userCode, request);
//        return ResponseEntity.ok(response);
//    }
//
//    @PatchMapping("deactivate/{userCode}")
//    public ResponseEntity<Acknowledgement> deactivateUser(@PathVariable Integer userCode) {
//        return ResponseEntity.ok(service.deactivateUser(userCode));
//    }
//
//
//}
