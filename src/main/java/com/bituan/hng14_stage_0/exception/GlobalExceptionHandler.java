package com.bituan.hng14_stage_0.exception;

import com.bituan.hng14_stage_0.model.ErrorMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BadRequest.class)
    public ResponseEntity<ErrorMessage> handleBadRequest (BadRequest ex) {

        ErrorMessage errorMessage = new ErrorMessage("error", ex.getMessage());
        return new ResponseEntity<>(errorMessage, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UnprocessableEntity.class)
    public ResponseEntity<ErrorMessage> handleUnprocessableEntity (UnprocessableEntity ex) {

        ErrorMessage errorMessage = new ErrorMessage("error", ex.getMessage());
        return new ResponseEntity<>(errorMessage, HttpStatus.UNPROCESSABLE_ENTITY);
    }

    @ExceptionHandler(ServerException.class)
    public ResponseEntity<ErrorMessage> handleServerException (ServerException ex) {

        ErrorMessage errorMessage = new ErrorMessage("error", ex.getMessage());
        return new ResponseEntity<>(errorMessage, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(GenderizeApiException.class)
    public ResponseEntity<ErrorMessage> handleGenderizeApiException (GenderizeApiException ex) {

        ErrorMessage errorMessage = new ErrorMessage("error", ex.getMessage());
        return new ResponseEntity<>(errorMessage, HttpStatus.valueOf(ex.getStatus()));
    }
}
