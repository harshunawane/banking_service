package com.neftverification_service.exception;

import com.neftverification_service.utility.Apiresponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionalHandler {

    @ExceptionHandler(IsfcverficationFailedException.class)
    public ResponseEntity<Apiresponse> handleIsfcverficationFailedException(
            IsfcverficationFailedException ex) {

        Apiresponse apiresponse = new Apiresponse();
        apiresponse.setMessage(ex.getMessage());
        apiresponse.setErrorCode(HttpStatus.BAD_REQUEST.value());
        apiresponse.setStatus("Invalid");
        apiresponse.setTimestamp(LocalDateTime.now());
          return new ResponseEntity<>(apiresponse,   HttpStatus.BAD_REQUEST);
    }
}
