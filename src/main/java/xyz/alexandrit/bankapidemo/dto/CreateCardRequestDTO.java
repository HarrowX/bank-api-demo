package xyz.alexandrit.bankapidemo.dto;

import jakarta.validation.constraints.*;
import xyz.alexandrit.bankapidemo.enums.CardStatuses;

import java.math.BigDecimal;
import lombok.Data;


@Data
public class CreateCardRequestDTO {

    @NotBlank
    private String maskedCardNumber;
    @NotNull
    @Min(2) @Max(10)
    private Integer expiryYears;
    @NotBlank
    private CardStatuses cardStatus;
    @NotNull @Positive
    private BigDecimal balance;

}
