package tn.pi.exeptions;

public class CustomerAllReadyException extends RuntimeException {
    public CustomerAllReadyException(String message) {
        super(message);
    }
}
