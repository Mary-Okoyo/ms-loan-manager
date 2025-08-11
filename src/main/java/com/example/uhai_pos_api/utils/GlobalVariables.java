package com.example.uhai_pos_api.Utils;



/**
 * The type Global variables.
 */
public class GlobalVariables {
    /**
     * The constant LABEL_USERNAME.
     */
    public static final String LABEL_USERNAME = "username";

    /**
     * The constant LABEL_PHRASE_KEY.
     */
    public static final String LABEL_PHRASE_KEY = "password";

    /**
     * The constant LOG_PROFILE.
     */
    public static final String LOG_PROFILE = "development";
    /**
     * The constant RESPONSE_CUSTOMER_FAILED_REQUEST.
     */
    /**
     * The constant RESPONSE_OPT_VALIDATE_SUCCESS.
     */
    public static final String RESPONSE_OPT_VALIDATE_SUCCESS = "Success.";

    public static final String RESPONSE_RECORD_FOUND = "Record Fetched Success.";

    /**
     * The constant RESPONSE_FAIL.
     */
    public static final String RESPONSE_FAIL = "FAILED";
    /**
     * The Logger format.
     */
    static final String LOGGER_FORMAT = "TransactionID={} | TransactionType={} | Process={} | ProcessDuration={} | Msisdn={} | SourceSystem={} | TargetSystem={}  | Response={} | ResponseCode={}  | ResponseMsg={} | ErrorDescription={} | RequestPayload={} | ResponsePayload={} | RequestHeaders={}";
    /**
     * The constant SOURCE_SYSTEM.
     */
    /*================================================
     * SOURCE SYSTEMS
     * ==============================================*/
    public static final String SOURCE_SYSTEM = "ms-recycled-msisdn-service";

    /**
     * The constant X_SOURCE_SYSTEM.
     */
    public static final String X_SOURCE_SYSTEM = "X-Histoical-DB-System";

    /**
     * The constant X_SOURCE_OPERATOR.
     */
    public static final String X_SOURCE_OPERATOR = "X-Source-Operator";

    /**
     * The constant RESPONSE_CODE_500.
     */
    /*================================================
     * RESPONSE CODES
     * ==============================================*/
    public static final int RESPONSE_CODE_500 = 500;

    public static final int RESPONSE_CODE_200 = 200;

    /**
     * The constant CUSTOM_CUSTOMER_FAILURE_MESSAGE.
     */
    public static final String CUSTOM_CUSTOMER_FAILURE_MESSAGE = "The OTP Request could not be processed at this time.";

    /**
     * The constant FAILED_AUTHENTICATION_FAILURE_MESSAGE.
     */
    public static final String FAILED_AUTHENTICATION_FAILURE_MESSAGE = "Failed authentication request.";
    /**
     * The constant SUCCESS_CUSTOMER_MESSAGE.
     */
    public static final String SUCCESS_CUSTOMER_MESSAGE = "Successfully Fetched Record";
    /**
     * The constant X_CORRELATION_CONVERSATION_ID.
     */
    public static final String X_CORRELATION_CONVERSATION_ID = "X-Correlation-ConversationID";
    /**
     * The constant X_MSISDN.
     */
    public static final String X_MSISDN = "X-MSISDN";

    /**
     * The constant SUCCESS.
     */
    public static final String SUCCESS = "SUCCESS";
    /**
     * The constant FAILED.
     */
    public static final String FAILED = "FAILED";
    /**
     * The constant TRANSACTION_TYPE.
     */
    public static final String TRANSACTION_TYPE = "LNM Send OTP Service";

    /**
     * The constant TARGET_SYSTEM.
     */
    public static final String TARGET_SYSTEM = "FAAS-RECYCLING-CORE";

    /**
     * The constant MISSING_OR_INCORRECT_PARAMETER.
     */
    public static final String MISSING_OR_INCORRECT_PARAMETER = "Missing or incorrect parameter";

    /**
     * The constant X_SOURCE_SYSTEM_NOT_AUTHORIZED.
     */
    public static final String X_SOURCE_SYSTEM_NOT_AUTHORIZED = "The source system %s is not authorized to use this service.";
    /**
     * The constant STATIC_KEY.
     */
    public static final String STATIC_KEY = "7MXED12UvOnLa5Zh";

    public static final String FAILED_TO_SEND_MESSAGE = "Failed to send message to tibco";

    private GlobalVariables() {
    }
}
