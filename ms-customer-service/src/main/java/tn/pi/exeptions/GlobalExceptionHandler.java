package tn.pi.exeptions;

import org.hibernate.annotations.NotFound;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import tn.pi.dtos.ErrorResponseDTO;

import java.time.LocalDateTime;
@ControllerAdvice

public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {



    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        return super.handleMethodArgumentNotValid(ex, headers, status, request);
    }

    @ExceptionHandler(CustomerNotfoundException.class)
    public ResponseEntity<ErrorResponseDTO> HandleCustomerNotFoundException(CustomerNotfoundException ex, WebRequest request) {
        ErrorResponseDTO errorResponsedto = new ErrorResponseDTO(request.getDescription(false  ), HttpStatus.NOT_FOUND, ex.getMessage(), LocalDateTime.now());
        return new ResponseEntity<>(errorResponsedto, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(CustomerAllReadyException.class)
    public ResponseEntity<ErrorResponseDTO> HandleCustomerAllReadyException(CustomerAllReadyException ex, WebRequest request) {
        ErrorResponseDTO errorResponsedto = new ErrorResponseDTO(request.getDescription(false  ), HttpStatus.BAD_REQUEST, ex.getMessage(), LocalDateTime.now());
        return new ResponseEntity<>(errorResponsedto, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(PhoneAlreadyExistsException.class)

    public ResponseEntity<ErrorResponseDTO> HandlePhoneAlreadyExistsException(PhoneAlreadyExistsException ex, WebRequest request) {
        ErrorResponseDTO errorResponseDto = new ErrorResponseDTO(request.getDescription(false  ), HttpStatus.BAD_REQUEST, ex.getMessage(), LocalDateTime.now());
        return new ResponseEntity<>(errorResponseDto, HttpStatus.BAD_REQUEST);
    }
}
