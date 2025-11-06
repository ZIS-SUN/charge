package com.evcharge.common;

/**
 * 错误码常量
 */
public interface ErrorCode {
    
    // 通用错误码
    int SUCCESS = 200;
    int BAD_REQUEST = 400;
    int UNAUTHORIZED = 401;
    int FORBIDDEN = 403;
    int NOT_FOUND = 404;
    int CONFLICT = 409;
    int INTERNAL_ERROR = 500;
    
    // 业务错误码 20xxx
    int USER_NOT_FOUND = 20001;
    int USER_DISABLED = 20002;
    int USERNAME_EXISTS = 20003;
    int PASSWORD_ERROR = 20004;
    int BALANCE_INSUFFICIENT = 20005;
    
    int PILE_NOT_AVAILABLE = 20101;
    int PILE_NOT_FOUND = 20102;
    int STATION_NOT_FOUND = 20103;
    
    int ORDER_NOT_FOUND = 20201;
    int ORDER_STATUS_ERROR = 20202;
}

