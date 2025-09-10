package xyz.alexandrit.bankapidemo.dto;

import xyz.alexandrit.bankapidemo.enums.CardStatuses;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;


@Data
public class CardResponseDTO {

    private String maskedCardNumber;
    private Date expirationDate;
    private CardStatuses cardStatus;
    private BigDecimal balance;

}
