package com.pulseInsight.exception;


import com.pulseInsight.exception.pulseexceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * central exp handling
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler (PulseInsightException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFoundException(PulseInsightException ex) {

        return new ResponseEntity<>( new ErrorResponse (ex.getCode(), ex.getErrorDetail ()) ,HttpStatus.NOT_FOUND);

    }
    @ExceptionHandler (PulseInsightOtpNotFoundException.class)
    public ResponseEntity<ErrorResponse> handlePulseInsightNotFoundException(PulseInsightOtpNotFoundException ex) {

        return new ResponseEntity<>( new ErrorResponse (ex.getCode(), ex.getErrorDetails ()) ,HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler (PulseInsightAuthException.class)
    public ResponseEntity<ErrorResponse> handlePulseInsightAuthException(PulseInsightAuthException ex) {

        return new ResponseEntity<>( new ErrorResponse (ex.getCode(), ex.getErrorDetails ()) ,HttpStatus.UNAUTHORIZED);

    }

    @ExceptionHandler (PulseInsightMobileNoExceptions.class)
    public ResponseEntity<ErrorResponse> handlePulseInsightMobileNoException(PulseInsightMobileNoExceptions ex) {

        return new ResponseEntity<>( new ErrorResponse (ex.getCode (), ex.getErrorDetails ()) ,HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler (PulseInsightBookingException.class)
    public ResponseEntity<ErrorResponse> handlePulseInsightBookingException(PulseInsightBookingException ex) {

        return new ResponseEntity<>( new ErrorResponse (ex.getCode(), ex.getErrorDetail ()) ,HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler (PulseInsightCustomerException.class)
    public ResponseEntity<ErrorResponse> handlePulseInsightCustomerException(PulseInsightCustomerException ex) {

        return new ResponseEntity<>( new ErrorResponse (ex.getCode(), ex.getErrorDetail ()) ,HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler (PulseInsightNotFountException.class)
    public ResponseEntity<ErrorResponse> handlePulseInsightNotFountException(PulseInsightNotFountException ex) {

        return new ResponseEntity<> (new ErrorResponse (ex.getCode (), ex.getErrorDetails ()), HttpStatus.NOT_FOUND);

    }
        @ExceptionHandler (PulseInsightEmployeeException.class)
        public ResponseEntity<ErrorResponse> handlePulseInsightEmployeeException(PulseInsightEmployeeException ex) {

            return new ResponseEntity<>( new ErrorResponse (ex.getCode(), ex.getErrorDetail ()) ,HttpStatus.NOT_FOUND);
    }
}
