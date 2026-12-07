package com.example.Books.Handler;

import com.example.Books.Exceptions.MediaErrorException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(MediaErrorException.class)
    private ResponseEntity<RestErrorMessage> mediaErrorExceptionHandler (MediaErrorException mediaErrorException){
        RestErrorMessage restErrorMessage = new RestErrorMessage(HttpStatus.UNSUPPORTED_MEDIA_TYPE, mediaErrorException.getMessage());
        return ResponseEntity.status(HttpStatus.UNSUPPORTED_MEDIA_TYPE).body(restErrorMessage);
    }

}
