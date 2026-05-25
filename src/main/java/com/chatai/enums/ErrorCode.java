package com.chatai.enums;

public enum ErrorCode {

    SUCCESS("0000", "success"),
    INVALID_PARAMETER("1001", "invalid parameter"),
    AGENT_NOT_FOUND("2001", "agent not found"),
    SYSTEM_ERROR("9999", "system error");

    private final String code;
    private final String message;
    
    private ErrorCode(String code, String message) {
    	this.code = code;
    	this.message = message;
    }
    
    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
    
}
