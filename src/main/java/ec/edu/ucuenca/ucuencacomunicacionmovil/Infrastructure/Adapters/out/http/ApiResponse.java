package ec.edu.ucuenca.ucuencacomunicacionmovil.Infrastructure.Adapters.out.http;
/**
 * Represents a generic API response structure used across different services.
 * This class encapsulates a generic response format with a status, optional message, and a data object of any type.
 *
 * @param <T> The type of the data object included in the response. This allows the ApiResponse to be flexible,
 *           carrying various types of payloads.
 */
public class ApiResponse<T> {
    private String status; // The status code (or message) typically representing success or failure of the API call.
    private String message; // Additional information about the API response, typically used for providing error messages or details.
    private T objeto; // The data object of type T, which can hold any type of data associated with the response.

    /**
     * Constructs a new ApiResponse with the specified status and data object.
     *
     * @param status The status of the response, typically indicating success or failure.
     * @param objeto The data object of type T to be included in the response.
     */
    public ApiResponse(String status, T objeto) {
        this.status = status;
        this.objeto = objeto;
    }

    /**
     * Constructs a new ApiResponse with a status and a message. This constructor is typically used when there is no
     * data object to return or the response is purely informational.
     *
     * @param status The status of the response.
     * @param message A message providing additional details about the response.
     */
    public ApiResponse(String status, String message) {
        this.status = status;
        this.message = message;
    }

    /**
     * Returns the status of the response.
     *
     * @return The status code or message as a String.
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * Sets the status of the response.
     *
     * @param status The status code or message to set.
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Returns the message associated with the response, if any.
     *
     * @return The message as a String, or null if no message was set.
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * Returns the data object included in the response.
     *
     * @return The data object of type T.
     */
    public T getObjeto() {
        return this.objeto;
    }

    /**
     * Sets the data object for the response.
     *
     * @param objeto The data object of type T to include in the response.
     */
    public void setObjeto(T objeto) {
        this.objeto = objeto;
    }
}