//package com.example.uhai_pos_api.authentication.service;
//
//
//import com.example.uhai_pos_api.authentication.Tokenizer;
//import com.example.uhai_pos_api.authentication.entity.User;
//import com.example.uhai_pos_api.authentication.response.AuthenticationResponse;
//import com.example.uhai_pos_api.authentication.response.JwtResponse;
//import com.example.uhai_pos_api.exceptions.RecyclingCoreAPIAuthenticationHandler;
//import com.example.uhai_pos_api.utils.LogsManager;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//import reactor.core.publisher.Mono;
//
//import java.nio.charset.StandardCharsets;
//import java.text.SimpleDateFormat;
//import java.util.Base64;
//import java.util.Map;
//
//import static com.example.uhai_pos_api.utils.GlobalVariables.*;
//
//
////@Service
//public class AuthenticationServiceImpl implements AuthenticationService {
//    @Value("${app.user.id}")
//    Long appliactionUserId;
//    @Value("${app.user.token.consumer-key}")
//    String applicationConsumerKey;
//    @Value("${app.user.token.consumer-secret}")
//    String applicationConsumerSecret;
//    @Value("${app.token.expires-minute}")
//    int expirationTime;
//    private final Tokenizer tokenizer;
//    private final PasswordEncoder passwordEncoder;
//    public AuthenticationServiceImpl(Tokenizer tokenizer, PasswordEncoder passwordEncoder) {
//        this.tokenizer = tokenizer;
//        this.passwordEncoder = passwordEncoder;
//    }
//    String timeStamp = new SimpleDateFormat("MM.dd.HHmmss").format(new java.util.Date());
//    @Override
//    public Mono<AuthenticationResponse> authentication(Map<String, String> headers) {
//
//        //Get user credentials from headers
//        User unAuthorizedUser = getUserCredentials(headers);
//
//        //Authenticate the user using the credentials shared on basic Auth
//        return findByConsumerKey(unAuthorizedUser.getConsumerKey(), headers)
//                .flatMap(user -> {
//                    System.out.println("unAuthorizedUser.getConsumerSecret(): " + unAuthorizedUser.getConsumerSecret());
//                    System.out.println("user.getConsumerSecret(): " + user.getConsumerSecret());
//
//                    if
//                    (passwordEncoder.matches(unAuthorizedUser.getConsumerSecret(),
//                            user.getConsumerSecret())) {
//                        return Mono.just(user.getId())
//                                .flatMap(userId -> {
//                                    AuthenticationResponse responseHandler
//                                            = responseHandler(tokenizer.tokenize(Long.toString(userId)), "Token generated successfully", "200");
//
//                                    LogsManager.info(
//                                            SOURCE_SYSTEM,
//                                            timeStamp,
//                                            RESPONSE_RECORD_FOUND,
//                                            "ms-recycling-core-api/ms-get-token",
//                                            timeStamp,
//                                            unAuthorizedUser.getConsumerKey(),
//                                            X_SOURCE_SYSTEM,
//                                            "Get-token",
//                                            SUCCESS,
//                                            String.valueOf(RESPONSE_CODE_200),
//                                            SUCCESS,
//                                            null,
//                                            unAuthorizedUser.getConsumerKey(),
//                                            responseHandler.toString(),
//                                            headers.toString()
//                                    );
//                                    return Mono.just(responseHandler);
//                                });
//                    } else {
//                        LogsManager.warn(
//                                SOURCE_SYSTEM,
//                                timeStamp,
//                                RESPONSE_FAIL,
//                                "ms-recycling-core-api/ms-get-secret",
//                                timeStamp,
//                                unAuthorizedUser.getConsumerKey(),
//                                X_SOURCE_SYSTEM,
//                                "Get-Consumer-Secret",
//                                FAILED_AUTHENTICATION_FAILURE_MESSAGE,
//                                403,
//                                FAILED_AUTHENTICATION_FAILURE_MESSAGE,
//                                FAILED_AUTHENTICATION_FAILURE_MESSAGE,
//                                unAuthorizedUser.toString(),
//                                FAILED_AUTHENTICATION_FAILURE_MESSAGE,
//                                headers.toString()
//                        );
//                        return Mono.error(new RecyclingCoreAPIAuthenticationHandler("Invalid credentials"));
//                    }
//                });
//    }
//
//    public Mono<User> findByConsumerKey(String consumerKey, Map<String, String> headers) {
//        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
//        String encodedPassword = encoder.encode(applicationConsumerSecret);
//        if (consumerKey.equals(applicationConsumerKey)) {
//            User user = new User();
//            user.setId(appliactionUserId);
//            user.setConsumerKey(applicationConsumerKey);
//            user.setConsumerSecret(encodedPassword);
//            return Mono.just(user);
//        } else {
//            LogsManager.warn(SOURCE_SYSTEM,
//                    timeStamp,
//                    RESPONSE_FAIL,
//                    "ms-recycling-core-api/get-token",
//                    timeStamp,
//                    consumerKey,
//                    X_SOURCE_SYSTEM,
//                    "Get-token",
//                    FAILED_AUTHENTICATION_FAILURE_MESSAGE,
//                    401,
//                    FAILED_AUTHENTICATION_FAILURE_MESSAGE,
//                    FAILED_AUTHENTICATION_FAILURE_MESSAGE,
//                    consumerKey,
//                    null,
//                    headers.toString());
//            return Mono.error( new RecyclingCoreAPIAuthenticationHandler("Invalid credentials"));
//        }
//    }
//
//    public User getUserCredentials(Map<String, String> headers) {
//        //get Authorization key from headers
//        String authorizationHeaders = headers.containsKey("Authorization")?headers.get("Authorization"):headers.get("authorization");
//        //Split to get the encode base64 String
//        String[] decodeAuthorization = authorizationHeaders.split(" ");
//
//        //Decode the string
//        byte[] decoded = Base64.getDecoder().decode(decodeAuthorization[1]);
//        String decodedStr = new String(decoded, StandardCharsets.UTF_8);
//
//        //Split to get password and username
//        String[] credentials = decodedStr.split(":");
//        User user = new User();
//        user.setConsumerKey(credentials[0]);
//        user.setConsumerSecret(credentials[1]);
//        return user;
//    }
//
//    public AuthenticationResponse responseHandler(String token, String message, String responseCode) {
//        //Define various projects
//        AuthenticationResponse response = new AuthenticationResponse();
//        response.setResponseDescription(message);
//        response.setResponseCode(responseCode);
//
//        JwtResponse jwtResponse = new JwtResponse();
//        jwtResponse.setExpiry(String.valueOf(expirationTime * 60));
//        jwtResponse.setToken(token);
//
//        response.setJwt(jwtResponse);
//        return response;
//    }
//}