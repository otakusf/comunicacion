package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http;


import lombok.Getter;

@Getter
public class CustomException extends Exception {
    // You can add more fields as needed.
    private final ErrorCode errorCode;  // Assuming you have an enum for error codes

    public CustomException(String message, Throwable cause, ErrorCode errorCode) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public CustomException(String message, ErrorCode errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

}
