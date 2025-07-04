//package com.example.uhai_pos_api.security.user.imp;
//
//
//import com.example.uhai_pos_api.common.Acknowledgement;
//import com.example.uhai_pos_api.common.Status;
//import com.example.uhai_pos_api.common.dto.ApiResponse;
//import com.example.uhai_pos_api.common.dto.Header;
//import com.example.uhai_pos_api.security.role.model.Role;
//import com.example.uhai_pos_api.security.role.repository.RoleRepository;
//import com.example.uhai_pos_api.security.user.ChangePasswordRequest;
//import com.example.uhai_pos_api.security.user.UserService;
//import com.example.uhai_pos_api.security.user.dto.UpdateUser;
//import com.example.uhai_pos_api.security.user.enums.UserStatus;
//import com.example.uhai_pos_api.security.user.model.User;
//import com.example.uhai_pos_api.security.user.repository.UserRepository;
//import jakarta.transaction.Transactional;
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//import java.security.Principal;
//import java.time.Instant;
//import java.util.Calendar;
//import java.util.UUID;
//
//@Service
//@RequiredArgsConstructor
//public class UserServiceImpl implements UserService {
//    private final UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder;
//    //private  final CountryRepository countryRepository;
//    private final RoleRepository roleRepository;
//
//    @Override
//    @Transactional
//    public ApiResponse<Void> updateRegister(Integer userId, UpdateUser request) {
//        // 1. Find user
//        User user = userRepository.findById(userId)
//                .orElseThrow(() -> new IllegalArgumentException("User not found"));
//
//        // 2. Update fields (partial update)
//        updateUserFields(user, request);
//
//        // 3. Validate and update Country (if provided)
////        if (request.getUserCountryCode() != null) {
////            Country newCountry = countryRepository.findByCountryCode(request.getUserCountryCode())
////                    .orElseThrow(() -> new IllegalArgumentException("Country not found"));
////            validateCountryStatus(newCountry); // Validate new country
////            user.setCountry(newCountry);
////        }
//
//        // 4. Validate and update Role (if provided)
//        if (request.getRoleId() != null) {
//            Role newRole = roleRepository.findByRoleCode(request.getRoleId())
//                    .orElseThrow(() -> new IllegalArgumentException("Role not found"));
//            validateRoleStatus(newRole); // Validate new role
//            user.setRole(newRole);
//        }
//
//        // 5. Save user
//        userRepository.save(user);
//
//        // 6. Build success response
//        return buildSuccessResponse();
//    }
//
//// Remove validation of existing Country/Role
//
//    // Validate Country status
////    private void validateCountryStatus(Country country) {
////        if (country.getCountryStatus() == Status.DELETED) {
////            throw new IllegalStateException("Country is deleted");
////        }
////    }
//
//    // Validate Role status
//    private void validateRoleStatus(Role role) {
//        if (role.getRoleStatus() == Status.INACTIVE) {
//            throw new IllegalStateException("Role is inactive");
//        }
//    }
//
//    // Partial update of user fields
//    private void updateUserFields(User user, UpdateUser request) {
//        if (request.getUserFirstname() != null) {
//            user.setFirstname(request.getUserFirstname());
//        }
//        if (request.getUserLastname() != null) {
//            user.setLastname(request.getUserLastname());
//        }
//        if (request.getUserEmail() != null) {
//            user.setEmail(request.getUserEmail());
//        }
//        if (request.getUserPhone() != null) {
//            user.setUserPhoneNumber(request.getUserPhone());
//        }
//    }
//
//    // Build success response
//    private ApiResponse<Void> buildSuccessResponse() {
//        Header header = Header.builder()
//                .responseCode(200)
//                .timestamp(Instant.now().toString())
//                .responseMessage("success")
//                .customerMessage("User updated successfully")
//                .conversationId(UUID.randomUUID().toString())
//                .build();
//        return new ApiResponse<>(header, null);
//    }
//
//
//
//    @Override
//    public void changePassword(ChangePasswordRequest request, Principal connectedUser) {
//        // Check if the Principal is null or not of the expected type
//        if (connectedUser == null || !(connectedUser instanceof UsernamePasswordAuthenticationToken)) {
//            throw new IllegalStateException("User not authenticated or invalid authentication type");
//        }
//
//        // Safely cast to get the principal
//        UsernamePasswordAuthenticationToken authToken = (UsernamePasswordAuthenticationToken) connectedUser;
//        User user = (User) authToken.getPrincipal();
//
//        // Verify current password
//        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
//            throw new IllegalStateException("Wrong password");
//        }
//
//        // Check if new passwords match
//        if (!request.getNewPassword().equals(request.getConfirmationPassword())) {
//            throw new IllegalStateException("New passwords do not match");
//        }
//
//        // Update and save the new password
//        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
//        userRepository.save(user);
//    }
//    @Override
//    public Page<User> findAll(Pageable pageable) {
//        return userRepository.findAll(pageable);
//    }
//
//    @Override
//    public User findByUserCode(Integer userCode) {
//        return userRepository.findById(userCode).orElseThrow(() ->
//                new IllegalStateException("User not found with code: "+ userCode));
//    }
//
//    @Override
//    public Acknowledgement deleteUser(Integer usercode) {
//        User user = userRepository.findById(usercode).orElseThrow(() -> new IllegalStateException("User not found with code: "+ usercode));
//        userRepository.delete(user);
//        return Acknowledgement
//                .builder()
//                .customizedMessage("deleted user")
//                .responseMessage("success")
//                .responseCode(200)
//                .transactionId(UUID.randomUUID().toString())
//                .timestamp(Calendar.getInstance().getTime().toString())
//                .build();
//    }
//
//    @Override
//    public Acknowledgement deactivateUser(Integer userCode) {
//        User user = userRepository.findById(userCode).orElseThrow(() -> new IllegalStateException("User not found with code: "+ userCode));
//
//        user.setUserStatus(UserStatus.INACTIVE);
//        userRepository.save(user);
//
//        return Acknowledgement
//                .builder()
//                .customizedMessage("user deactivated")
//                .responseMessage("success")
//                .responseCode(200)
//                .transactionId(UUID.randomUUID().toString())
//                .timestamp(Calendar.getInstance().getTime().toString())
//                .build();
//    }
//
//
//}
//
//
