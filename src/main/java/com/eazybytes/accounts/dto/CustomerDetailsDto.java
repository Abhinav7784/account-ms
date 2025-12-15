package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(
        name = "CustomerDetails",
        description = "Schema to hold Customer , Cards and Account information."
)
public class CustomerDetailsDto {

    @Schema(
            description = "Name of Customer" , example = "Abhinav Devkar"
    )

    @NotEmpty(message = "Name can not be null or empty.")
    @Size(min = 5, max = 30 ,message = "the length of customer name should be 5 to 30.")
    private  String name;


    @Schema(
            description = "Email of Customer" , example = "AbhinavDevkar@hotmail.com"
    )

    @NotEmpty(message = "Email can not be null or empty.")
    @Email(message = "Email address should be a valid value.")
    private  String email;


    @Schema(
            description = "Mobile number of Customer" , example = "7984656411"
    )
    @Pattern(regexp = "(^$|[0-9]{10})" , message = "Mobile number must be 10 digit.")
    private  String mobileNumber;


    @Schema(
            description = "Account Details Of Customer"
    )
    private AccountsDto accountsDto;

    @Schema(
            description = "Cards Details Of Customer"
    )
    private CardsDto cardsDto;

    @Schema(
            description = "Loans Details Of Customer"
    )
    private LoansDto loansDto;
}
