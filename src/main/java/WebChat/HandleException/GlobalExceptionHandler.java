package WebChat.HandleException;

import java.util.Collections;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import WebChat.Exception.DulicateUserException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DulicateUserException.class)
    public ResponseEntity<?> handleDuplicateUser(DulicateUserException ex) {
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST)
    	        .body(Collections.singletonMap("error", ex.getMessage()));
    }
}
