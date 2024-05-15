package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http;

public enum ErrorCode {
    NETWORK_ERROR("1001", "Error related to network communication"),
    PARSING_ERROR("1002", "Error related to parsing data"),
    DATABASE_ERROR("1003", "Error related to database operations"),
    VALIDATION_ERROR("1004", "Error related to data validation"),
    AUTHENTICATION_ERROR("1005", "Authentication failure"),
    AUTHORIZATION_ERROR("1006", "Authorization failure"),
    UNKNOWN_ERROR("9999", "Unknown error occurred");

    private final String code;
    private final String description;

    ErrorCode(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}

