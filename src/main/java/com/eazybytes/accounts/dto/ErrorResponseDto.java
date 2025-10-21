package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Schema(
        name = "Error Response",
        description = "Schema hold error response information."
)
@Data @AllArgsConstructor
public class ErrorResponseDto {

    @Schema(
            description = "API PATH invoked by client."
    )
    private String apiPath;

    @Schema(
            description = "Error code representing"
    )
    private HttpStatus errorCode;
    @Schema(
            description = "Error message representing"
    )
    private String errorMessage;

    @Schema(
            description = "Represent time when error happened"
    )
    private LocalDateTime errorTime;


}
