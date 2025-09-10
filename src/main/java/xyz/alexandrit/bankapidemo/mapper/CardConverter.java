package xyz.alexandrit.bankapidemo.mapper;

import org.springframework.stereotype.Component;
import xyz.alexandrit.bankapidemo.dto.CardResponseDTO;
import xyz.alexandrit.bankapidemo.dto.CreateCardRequestDTO;
import xyz.alexandrit.bankapidemo.entity.Card;

import java.util.Date;

@Component
public class CardConverter {

    public Card toEntity(CreateCardRequestDTO dto) {
        Card card = new Card();
        card.setStatus(dto.getCardStatus());
        card.setBalance(dto.getBalance());

        Date now = new Date();
        int expiryYears = dto.getExpiryYears() != null ? dto.getExpiryYears() : 5;
        long expirationTime = now.getTime() + ((long) expiryYears * 365 * 24 * 60 * 60 * 1000L);
        card.setExpiryDate(new Date(expirationTime));

        // Маскируем номер карты (пример: 1234 -> ****1234)
        String masked = "****" + dto.getMaskedCardNumber().substring(
                Math.max(0, dto.getMaskedCardNumber().length() - 4)
        );
        // Это поле будет заполнено только в DTO
        return card;
    }

    public CardResponseDTO toDto(Card card) {
        CardResponseDTO dto = new CardResponseDTO();
        dto.setCardStatus(card.getStatus());
        dto.setBalance(card.getBalance());
        dto.setExpirationDate(card.getExpiryDate());

        // Маскируем номер карты
        if (card.getCardNumber() != null && card.getCardNumber().length() >= 4) {
            dto.setMaskedCardNumber("****" + card.getCardNumber().substring(card.getCardNumber().length() - 4));
        } else {
            dto.setMaskedCardNumber("****");
        }

        return dto;
    }
}