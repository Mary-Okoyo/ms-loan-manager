package com.pezesha.loanmanager.exception;


import com.pezesha.loanmanager.common.WsResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import java.net.BindException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<WsResponse> handleGenericException(Exception ex) {
        WsResponse wsResponse = new WsResponse().setApiResponse("500", "Error Occurred", ex.getMessage(), null);
        return new ResponseEntity<>(wsResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler({EntityNotFoundException.class, NoSuchElementException.class})
    public ResponseEntity<WsResponse> handleEntityNotFound(Exception ex) {
        WsResponse wsResponse = new WsResponse().setApiResponse("404", "Data not found", ex.getMessage(), null);
        return new ResponseEntity<>(wsResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler({IllegalArgumentException.class,
            BindException.class,
            MissingServletRequestParameterException.class,
            HttpMessageNotReadableException.class,
            MethodArgumentTypeMismatchException.class})
    public ResponseEntity<WsResponse> handleBadInput(Exception ex) {
        WsResponse wsResponse = new WsResponse().setApiResponse("400", "Error Occurred", ex.getMessage(), null);
        return new ResponseEntity<>(wsResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler({DataIntegrityViolationException.class,
            ConstraintViolationException.class,
            SQLIntegrityConstraintViolationException.class })
    public ResponseEntity<WsResponse> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
        WsResponse wsResponse = new WsResponse().setApiResponse("409", "Data Conflict", ex.getMessage(), null);
        return new ResponseEntity<>(wsResponse, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<WsResponse> handleValidationErrors(MethodArgumentNotValidException ex) {
        String orderedErrorMessages = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .distinct() // Optional: remove duplicates
                .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < list.size(); i++) {
                        sb.append(i + 1).append(") ").append(list.get(i)).append("\n");
                    }
                    return sb.toString().trim();
                }));

        WsResponse wsResponse = new WsResponse().setApiResponse("400", "Error Occurred", orderedErrorMessages, null);
        return new ResponseEntity<>(wsResponse, HttpStatus.BAD_REQUEST);
    }

}
