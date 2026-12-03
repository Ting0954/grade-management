package com.lab.score.exception;

/**
 * 统一业务异常（实验三分层重构）。
 * Service 校验失败、DAO 数据访问失败都包装为本异常向上抛，
 * 由 Servlet 统一捕获并回显到页面，避免各处直接抛 RuntimeException 造成处理方式不一致。
 */
public class BusinessException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
