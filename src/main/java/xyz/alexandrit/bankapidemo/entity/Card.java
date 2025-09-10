package xyz.alexandrit.bankapidemo.entity;


import jakarta.persistence.*;
import lombok.Data;
import xyz.alexandrit.bankapidemo.enums.CardStatuses;

import java.math.BigDecimal;
import java.util.Date;

@Data
@Entity
@Table(name = "cards")
public class Card {

    @Id
    @Column(name = "card_number")
    private String cardNumber;

    @Column(nullable = false)
    private Date expiryDate;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private CardStatuses status;

    @Column(nullable = false)
    private BigDecimal balance;

}
