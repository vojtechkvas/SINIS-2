package cz.cvut.fit.kvasvojt.sinis.myInterfaces.exceptionHandler;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.*;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.TimeConflictException;
import cz.cvut.fit.kvasvojt.sinis.printer.business.exception.PriceForPrinterResourceHasGapException;
import cz.cvut.fit.kvasvojt.sinis.printer.business.exception.PrinterTransactionBalanceException;
import cz.cvut.fit.kvasvojt.sinis.stuff.business.exception.NumberOfStuffAssigmentExceededMaximumException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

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

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public Map<String, Object> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        Map<String, Object> errorResponse = new HashMap<>();
        if (ex.getCause() instanceof JsonMappingException) {
            JsonMappingException jsonMappingException = (JsonMappingException) ex.getCause();
            if (jsonMappingException instanceof InvalidFormatException) {
                InvalidFormatException invalidFormatException = (InvalidFormatException) jsonMappingException;
                String fieldName = invalidFormatException.getPath().get(0).getFieldName();
                Object fieldValue = invalidFormatException.getValue();
                String message = "Invalid value for field '" + fieldName + "': " + fieldValue + ".";
                errorResponse.put("message", message);
                errorResponse.put("validValues", invalidFormatException.getTargetType().getEnumConstants());
                return errorResponse;
            }
        }
        errorResponse.put("message", "Malformed JSON request or invalid request body.");
        return errorResponse;
    }


    @ExceptionHandler({EntityAlreadyAssignedException.class, EntityAlreadyDeletedException.class, AttributeOfEntityTakenException.class, TimeConflictException.class, PriceForPrinterResourceHasGapException.class, PrinterTransactionBalanceException.class, FailToSaveOrInsertInDatabaseException.class, NumberOfStuffAssigmentExceededMaximumException.class, EntityAlreadyCreatedException.class, IllegalArgumentException.class})
    @ResponseStatus(HttpStatus.CONFLICT)
    @ResponseBody
    public Map<String, Object> handleEntityAlreadyDeletedException(Exception ex) {
        Map<String, Object> response = new HashMap<>();
        //  response.put("error", "Conflict");
        response.put("message", ex.getMessage());
        //     response.put("timestamp", LocalDateTime.now());
        //     response.put("status", HttpStatus.CONFLICT.value());
        return response;
    }


    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    @ResponseBody
    public Map<String, Object> handleDataIntegrityViolationException(DataIntegrityViolationException ex) {
        Map<String, Object> response = new HashMap<>();

        String errorMessage = ex.getMessage();
        String error = errorMessage.substring(errorMessage.indexOf("[ERROR:") + 7, errorMessage.indexOf("Detail:"));
        String detail = errorMessage.substring(errorMessage.indexOf("Detail:") + 7, errorMessage.indexOf("]"));

        response.put("ERROR", error.trim());
        response.put("Detail", detail.trim());
        return response;
    }

    @ExceptionHandler({EntityNotFoundException.class})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    public Map<String, Object> handleEntityNotFoundException(EntityNotFoundException ex) {
        Map<String, Object> response = new HashMap<>();
        //    response.put("error", "NOT_FOUND");
        response.put("message", ex.getMessage());
        //     response.put("timestamp", LocalDateTime.now());
        //     response.put("status", HttpStatus.CONFLICT.value());

        return response;
    }

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ResponseBody
    public Map<String, Object> handleIllegalStateException(IllegalStateException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", ex.getMessage());
        //     response.put("timestamp", LocalDateTime.now());
        //     response.put("status", HttpStatus.CONFLICT.value());

        return response;
    }

    @ExceptionHandler(org.springframework.security.access.AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public Map<String, Object> handleAccessDeniedException(org.springframework.security.access.AccessDeniedException ex) {

        Map<String, Object> response = new HashMap<>();
        response.put("message", ex.getMessage());

        return response;
    }


    @ExceptionHandler(MyAuthenticationException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    @ResponseBody
    public Map<String, Object> handleResourceForbiddenException(MyAuthenticationException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", ex.getMessage());

        return response;
    }
}
