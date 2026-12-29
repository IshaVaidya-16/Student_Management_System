package com.learning.student_management.exception;
import org.springframework.http.ResponseEntity;
import com.learning.student_management.dto.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.validation.FieldError;

@RestControllerAdvice
public class GlobalExceptionHandler {

//    "When this particular exception occurs in a controller request, execute this method."
//    MethodArgumentNotValidException ex
//    MethodArgumentNotValidException is the exception type.
//    ex is the actual exception object.
//    It contains information about the validation failure.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex)
    {
        List<String> errors=new ArrayList<>();
        for(FieldError error: ex.getBindingResult().getFieldErrors())
        {
            errors.add(error.getDefaultMessage());
        }
        ErrorResponse errorResponse=new ErrorResponse();
        errorResponse.setStatus(400);
        errorResponse.setMessage("Validation Failed");
        errorResponse.setErrors(errors);
        errorResponse.setTimestamp(LocalDateTime.now());
        return ResponseEntity.badRequest().body(errorResponse);

    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(
            ResourceNotFoundException ex) {

        ErrorResponse errorResponse = new ErrorResponse();

        errorResponse.setStatus(404);
        errorResponse.setMessage(ex.getMessage());
        errorResponse.setErrors(null);
        errorResponse.setTimestamp(LocalDateTime.now());

        return ResponseEntity.status(404).body(errorResponse);
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(
            IllegalArgumentException ex) {

        ErrorResponse errorResponse = new ErrorResponse();

        errorResponse.setStatus(400);
        errorResponse.setMessage(ex.getMessage());
        errorResponse.setErrors(null);
        errorResponse.setTimestamp(LocalDateTime.now());

        return ResponseEntity.badRequest().body(errorResponse);
    }
}
