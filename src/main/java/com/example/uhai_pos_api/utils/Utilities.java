package com.example.uhai_pos_api.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpHeaders;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * The type Utilities.
 */
public class Utilities {
    private Utilities() {
    }

    /**
     * Parse to json string string.
     *
     * @param object the object
     * @return the string
     */
    public static String parseToJsonString(Object object) {
        var objectMapper = new ObjectMapper();
        try {
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException ex) {
            return "";
        }
    }

    /**
     * Format msisdn string.
     *
     * @param msisdn the msisdn
     * @return the string
     */
    public static String formatMsisdn(String msisdn) {
        if (msisdn.length() > 9) {
            msisdn = msisdn.substring(msisdn.length() - 9);
        }
        return "254".concat(msisdn);
    }

    /**
     * Validate content boolean.
     *
     * @param regex  the regex
     * @param header the header
     * @return the boolean
     */
    public static boolean validateContent(String regex, String header) {
        var pattern = Pattern.compile(regex);
        var matcher = pattern.matcher(header);
        return matcher.matches();
    }

    /**
     * Http header value string.
     *
     * @param httpHeaders the http headers
     * @param key         the key
     * @return the string
     */
    public static String httpHeaderValue(HttpHeaders httpHeaders, String key){
        Optional<List<String>> optionalS = Optional.ofNullable(httpHeaders.get(key));
        if (optionalS.isPresent()){
            Optional<String> optionalS1 = Optional.ofNullable(optionalS.get().get(0));
            return optionalS1.orElse("");
        }
        return "";
    }


    /**
     * Log headers string.
     *
     * @param httpHeaders the http headers
     * @return the string
     */
    public static String logHeaders(HttpHeaders httpHeaders) {
        List<String> badHeaders = new ArrayList<>();
        badHeaders.add("authorization");
        badHeaders.add("postman-token");
        badHeaders.add("X-MessageID");
        badHeaders.add("X-DeviceInfo");
        badHeaders.add("X-DeviceId");
        badHeaders.add("X-DeviceToken");
        badHeaders.add("Authorization");

        return httpHeaders
                .keySet()
                .stream()
                .filter(header -> !badHeaders.contains(header))
                .map(header -> header + " : " + httpHeaderValue(httpHeaders, header) + System.lineSeparator())
                .collect(Collectors.joining());
    }
}
