package cz.cvut.fit.kvasvojt.sinis.myInterfaces.exception;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.RoleAssignmentExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
@RestController
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return errors;
    }

/*
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("error", "Bad Request");
        response.put("message", "Validation failed for object. Error count: " + ex.getBindingResult().getErrorCount());
        response.put("errors", getValidationErrors(ex));
        response.put("timestamp", LocalDateTime.now());
        response.put("status", HttpStatus.BAD_REQUEST.value());

        return ResponseEntity.badRequest().body(response);
    }
*/
/*
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {

        Map<String, Object> response = new HashMap<>();
        response.put("error", "Bad Request");
        response.put("message", "JSON parse error: " + ex.getMessage());
        response.put("timestamp", LocalDateTime.now());
        response.put("status", HttpStatus.BAD_REQUEST.value());

        return ResponseEntity.badRequest().body(response);


//        String errorMessage = "JSON parse error: " + ex.getMessage();
//        ErrorResponse errorResponse = new ErrorResponse("Bad Request", errorMessage, HttpStatus.BAD_REQUEST.value(), LocalDateTime.now());
//        return ResponseEntity.badRequest().body(errorResponse);
     }
 */
@ExceptionHandler(HttpMessageNotReadableException.class)
public ResponseEntity<Map<String, Object>> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
    Map<String, Object> errorResponse = new HashMap<>();
    if (ex.getCause() instanceof JsonMappingException) {
        JsonMappingException jsonMappingException = (JsonMappingException) ex.getCause();
        if (jsonMappingException instanceof InvalidFormatException) {
            InvalidFormatException invalidFormatException = (InvalidFormatException) jsonMappingException;
            String fieldName = invalidFormatException.getPath().get(0).getFieldName();
            Object fieldValue = invalidFormatException.getValue();
            String message = "Invalid value for field '" + fieldName + "': " + fieldValue + ".";
            String validValues = getEnumValidValuesAsString(invalidFormatException.getTargetType().getEnumConstants());
            errorResponse.put("message", message);
            errorResponse.put("validValues", validValues);
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
    errorResponse.put("message", "Malformed JSON request or invalid request body.");
    return ResponseEntity.badRequest().body(errorResponse);
}

    private String getEnumValidValuesAsString(Object[] enumConstants) {
        StringBuilder validValues = new StringBuilder();
        validValues.append("Valid values are: ");
        for (Object constant : enumConstants) {
            validValues.append(constant.toString()).append(", ");
        }
        // Remove the trailing comma and space
        validValues.delete(validValues.length() - 2, validValues.length());
        return validValues.toString();
    }
    @ExceptionHandler(RoleAssignmentExistsException.class)
    public ResponseEntity<Map<String, Object>> handleRoleAssignmentExistsException(RoleAssignmentExistsException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("error", "Conflict");
        response.put("message", ex.getMessage());
        response.put("timestamp", LocalDateTime.now());
        response.put("status", HttpStatus.CONFLICT.value());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }


    @ExceptionHandler(EntityNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    public String handleEntityNotFoundException(EntityNotFoundException ex) {
        return "Entity not found: " + ex.getMessage();
    }




}
