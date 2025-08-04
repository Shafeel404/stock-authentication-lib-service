package in.trois.stock.auth.lib.service.response.payload;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * A standard structure for API error responses.
 */
@Data
@Builder
@NoArgsConstructor
@JsonInclude(Include.NON_NULL)
public class ApiError {

    private LocalDateTime timestamp; // The time the error occurred
    private HttpStatus status;       // HTTP status code
    private String message;          // High-level error message
    private String details;          // Additional specific details about the error
    private Set<String> validationErrors; // Validation errors, if applicable

    public ApiError(LocalDateTime timestamp, HttpStatus status, String message, String details, Set<String> validationErrors) {
        this.timestamp = timestamp;
        this.status = status;
        this.message = message;
        this.details = details;
        this.validationErrors = validationErrors;
    }
}