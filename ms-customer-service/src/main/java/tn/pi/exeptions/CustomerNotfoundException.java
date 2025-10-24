package tn.pi.exeptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class CustomerNotfoundException extends RuntimeException {
    public CustomerNotfoundException(String message) {

        super(message);
    }
}
