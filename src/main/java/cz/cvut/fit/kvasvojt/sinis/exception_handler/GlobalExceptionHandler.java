package cz.cvut.fit.kvasvojt.sinis.exception_handler;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.*;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.exception.CandidateDoesNotHaveOfflineVotesException;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.exception.FileStorageException;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.exception.MaximumVotesPerUserExceeded;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.exception.MemberCannotVoteException;
import cz.cvut.fit.kvasvojt.sinis.modules.email_sinis_alias.business.exception.MemberNeedsActiveEmailAliasException;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.exception.MemberCannotCheckIdentityException;
import cz.cvut.fit.kvasvojt.sinis.modules.network.business.exception.NumberOfActiveDevicesExceededException;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.exception.CannotUpdateCreditCardPaymentException;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.exception.PaymentMappingException;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.business.exception.PriceForPrinterResourceHasGapException;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.business.exception.PrinterTransactionBalanceException;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.business.exception.NumberOfStuffAssigmentExceededMaximumException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
@RestController
public class GlobalExceptionHandler {

    private static final String MESSAGE_KEY = "message";

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return errors;
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleValidationExceptions(MissingServletRequestParameterException ex) {

        Map<String, String> response = new HashMap<>();
        String paramName = ex.getParameterName().substring(0, 1).toUpperCase() + ex.getParameterName().substring(1);
        response.put(ex.getParameterName(), paramName + " cannot be blank");

        return response;
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {

        Map<String, Object> errorResponse = new HashMap<>();
        if (ex.getCause() instanceof JsonMappingException jsonMappingException && jsonMappingException instanceof InvalidFormatException invalidFormatException) {
            String fieldName = invalidFormatException.getPath().getFirst().getFieldName();
            Object fieldValue = invalidFormatException.getValue();
            String message = "Invalid value for field '" + fieldName + "': " + fieldValue + ".";
            errorResponse.put(MESSAGE_KEY, message);
            errorResponse.put("validValues", invalidFormatException.getTargetType().getEnumConstants());
            return errorResponse;
        }
        errorResponse.put(MESSAGE_KEY, "Malformed JSON request or invalid request body.");
        return errorResponse;
    }


    @ExceptionHandler({MaximumVotesPerUserExceeded.class, MemberDoesNotHaveValidMembershipException.class,
            MemberCannotCheckIdentityException.class,
            CannotUpdateCreditCardPaymentException.class, MemberNeedsActiveEmailAliasException.class,
            NumberOfActiveDevicesExceededException.class, CandidateDoesNotHaveOfflineVotesException.class,
            //  FileStorageException.class,
            MemberCannotVoteException.class,
            EntityAlreadyAssignedException.class,
            EntityAlreadyDeletedException.class, AttributeOfEntityTakenException.class, TimeConflictException.class,
            PriceForPrinterResourceHasGapException.class, PrinterTransactionBalanceException.class,
            NumberOfStuffAssigmentExceededMaximumException.class, EntityAlreadyCreatedException.class,
            //  IllegalArgumentException.class,
            PaymentMappingException.class})
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> handleEntityAlreadyDeletedException(Exception ex) {
        Map<String, Object> response = new HashMap<>();
        response.put(MESSAGE_KEY, ex.getMessage());
        return response;
    }


    @ExceptionHandler({FileStorageException.class,
            IllegalArgumentException.class,
    })
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> conflict(Exception ex) {
        Map<String, Object> response = new HashMap<>();
        response.put(MESSAGE_KEY, "Check you API, something went wrong.");
        return response;
    }


    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> handleDataIntegrityViolationException(DataIntegrityViolationException ex) {
        /*
        Map<String, Object> response = new HashMap<>();

        String errorMessage = ex.getMessage();
        String error = errorMessage.substring(errorMessage.indexOf("[ERROR:") + 7, errorMessage.indexOf("Detail:"));
        String detail = errorMessage.substring(errorMessage.indexOf("Detail:") + 7, errorMessage.indexOf("]"));

        response.put(MESSAGE_KEY, error.trim());
        response.put("detail", detail.trim());
        */
        Map<String, Object> response = new HashMap<>();
        response.put(MESSAGE_KEY, "Data integrity violation.");
        return response;
    }

    @ExceptionHandler({EntityNotFoundException.class, MyEntityNotFoundException.class})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> handleEntityNotFoundException(EntityNotFoundException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put(MESSAGE_KEY, ex.getMessage());

        return response;
    }

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, Object> handleIllegalStateException(IllegalStateException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put(MESSAGE_KEY, ex.getMessage());

        return response;
    }

    @ExceptionHandler({org.springframework.security.access.AccessDeniedException.class, HttpClientErrorException.Unauthorized.class, UsernameNotFoundException.class})
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public Map<String, Object> handleAccessDeniedException(Exception ex) {

        Map<String, Object> response = new HashMap<>();
        response.put(MESSAGE_KEY, ex.getMessage());

        return response;
    }


    @ExceptionHandler(MyAuthenticationException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public Map<String, Object> handleResourceForbiddenException(MyAuthenticationException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put(MESSAGE_KEY, ex.getMessage());

        return response;
    }
}
