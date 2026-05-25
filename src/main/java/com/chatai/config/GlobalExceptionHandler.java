package com.chatai.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.chatai.dto.AppResponse;
import com.chatai.enums.ErrorCode;
import com.chatai.exception.BusinessException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<AppResponse<Void>> handleBusinessException(BusinessException ex) {
        return ResponseEntity.ok(
                AppResponse.fail(ex.getErrorCode())
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<AppResponse<Void>> handleException(Exception ex) {
        return ResponseEntity
                .internalServerError()
                .body(AppResponse.fail(ErrorCode.SYSTEM_ERROR));
    }
}
