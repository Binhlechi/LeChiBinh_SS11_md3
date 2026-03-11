package org.example.ss11;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseError> handleException(Exception e) {

        // ghi log đầy đủ stack trace
        log.error("Lỗi hệ thống xảy ra: ", e);

        ApiResponseError error = new ApiResponseError(
                "INTERNAL_SERVER_ERROR",
                "Có lỗi xảy ra trong hệ thống"
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error);
    }
}
