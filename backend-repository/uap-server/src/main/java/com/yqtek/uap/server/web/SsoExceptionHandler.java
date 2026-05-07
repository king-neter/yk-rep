package com.yqtek.uap.server.web;

import com.yqtek.uap.server.core.SsoException;
import com.yqtek.uap.server.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class SsoExceptionHandler {

    /**
     * 处理单点登录业务异常
     *
     * @param: exception
     * @return: org.springframework.http.ResponseEntity<com.yqtek.uap.server.dto.ErrorResponse>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @ExceptionHandler(SsoException.class)
    public ResponseEntity<ErrorResponse> handleSsoException(SsoException exception) {
        return ResponseEntity.status(exception.getStatus())
                .body(ErrorResponse.fail(exception.getStatus().getReasonPhrase(), exception.getMessage()));
    }

    /**
     * 处理参数校验异常
     *
     * @param: exception
     * @return: org.springframework.http.ResponseEntity<com.yqtek.uap.server.dto.ErrorResponse>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException exception) {
        return ResponseEntity.badRequest()
                .body(ErrorResponse.fail("Bad Request", "Request body is invalid"));
    }

    /**
     * 处理未预期异常
     *
     * @param: exception
     * @return: org.springframework.http.ResponseEntity<com.yqtek.uap.server.dto.ErrorResponse>
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpectedException(Exception exception) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ErrorResponse.fail("Internal Server Error", exception.getMessage()));
    }
}
