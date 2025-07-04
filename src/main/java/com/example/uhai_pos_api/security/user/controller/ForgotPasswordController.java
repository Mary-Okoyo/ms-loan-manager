//package com.example.uhai_pos_api.security.user.controller;
//
//
//import com.example.uhai_pos_api.notification.EmailService;
//import com.example.uhai_pos_api.notification.email.dto.MailBody;
//import com.example.uhai_pos_api.security.user.dto.ChangePassword;
//import com.example.uhai_pos_api.security.user.model.ForgotPassword;
//import com.example.uhai_pos_api.security.user.model.User;
//import com.example.uhai_pos_api.security.user.repository.ForgotPasswordRepository;
//import com.example.uhai_pos_api.security.user.repository.UserRepository;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.web.bind.annotation.*;
//import java.time.Instant;
//import java.util.Date;
//import java.util.Objects;
//import java.util.Random;
//
//@RestController
//@RequestMapping("api/v1/forgotPassword")
//public class ForgotPasswordController {
//
//    private final UserRepository userRepository;
//    private final EmailService emailService;
//
//    private final ForgotPasswordRepository forgotPasswordRepository;
//
//    private final PasswordEncoder passwordEncoder;
//
//    public ForgotPasswordController(UserRepository userRepository, EmailService emailService, ForgotPasswordRepository forgotPasswordRepository, PasswordEncoder passwordEncoder) {
//        this.userRepository = userRepository;
//        this.emailService = emailService;
//        this.forgotPasswordRepository = forgotPasswordRepository;
//        this.passwordEncoder = passwordEncoder;
//    }
//
//
//    // send mail for email verification
//    @PostMapping("/verifyMail/{email}")
//    public ResponseEntity<String> verifyEmail(@PathVariable String email) {
//        User user = userRepository.findByEmail(email)
//                .orElseThrow(() -> new UsernameNotFoundException("Please provide an valid email!" + email));
//
//        int otp = otpGenerator();
//        Date expirationTime = new Date(System.currentTimeMillis() + 20 * 10000);
//
//        MailBody mailBody = MailBody.builder()
//                .to(email)
//                .text("This is the OTP for your Forgot Password request : " + otp)
//                .subject("OTP for Forgot Password request")
//                .build();
//
//        // Check if a ForgotPassword entry already exists for the user
//        ForgotPassword fp = forgotPasswordRepository.findByUser(user)
//               .orElseGet(ForgotPassword::new); // Create new if not exists
//
//        // Update OTP and expiration time
//        fp.setOtp(otp);
//        fp.setExpirationTime(expirationTime);
//        fp.setUser(user); // Ensure user is set, especially for new entries
//
//        // Save or update the entry
//        forgotPasswordRepository.save(fp);
//        emailService.sendSimpleMessage(mailBody);
//        forgotPasswordRepository.save(fp);
//
//        return ResponseEntity.ok("Email sent for verification!");
//    }
//
//    @PostMapping("/verifyOtp/{otp}/{email}")
//    public ResponseEntity<String> verifyOtp(@PathVariable Integer otp, @PathVariable String email) {
//        User user = userRepository.findByEmail(email)
//                .orElseThrow(() -> new UsernameNotFoundException("Please provide an valid email!"));
//
//        ForgotPassword fp = forgotPasswordRepository.findByOtpAndUser(otp, user)
//                .orElseThrow(() -> new RuntimeException("Invalid OTP for email: " + email));
//
//        if (fp.getExpirationTime().before(Date.from(Instant.now()))) {
//            forgotPasswordRepository.deleteById(fp.getFpid());
//            return new ResponseEntity<>("OTP has expired!", HttpStatus.EXPECTATION_FAILED);
//        }
//
//        return ResponseEntity.ok("OTP verified!");
//    }
//
//
//    @PostMapping("/changePassword/{email}")
//    public ResponseEntity<String> changePasswordHandler(@RequestBody ChangePassword changePassword,
//                                                        @PathVariable String email) {
//        if (!Objects.equals(changePassword.password(), changePassword.repeatPassword())) {
//            return new ResponseEntity<>("Please enter the password again!", HttpStatus.EXPECTATION_FAILED);
//        }
//
//        String encodedPassword = passwordEncoder.encode(changePassword.password());
//        userRepository.updatePassword(email, encodedPassword);
//
//        return ResponseEntity.ok("Password has been changed!");
//    }
//    private Integer otpGenerator() {
//        Random random = new Random();
//        return random.nextInt(100_000, 999_999);
//    }
//}
