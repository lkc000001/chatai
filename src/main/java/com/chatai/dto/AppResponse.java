package com.chatai.dto;

import com.chatai.enums.ErrorCode;

public record AppResponse<T>(
        String code,
        String message,
        T data
) {
	public static <T> AppResponse<T> success(T data) {

        return new AppResponse<>(
                ErrorCode.SUCCESS.getCode(),
                ErrorCode.SUCCESS.getMessage(),
                data
        );
    }

    public static <T> AppResponse<T> fail(ErrorCode errorCode) {

        return new AppResponse<>(
                errorCode.getCode(),
                errorCode.getMessage(),
                null
        );
    }
}
