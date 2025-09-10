package xyz.alexandrit.bankapidemo.service.impl;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import xyz.alexandrit.bankapidemo.dto.CardResponseDTO;
import xyz.alexandrit.bankapidemo.dto.CreateCardRequestDTO;
import xyz.alexandrit.bankapidemo.entity.Card;
import xyz.alexandrit.bankapidemo.mapper.CardConverter;
import xyz.alexandrit.bankapidemo.repository.CardRepository;
import xyz.alexandrit.bankapidemo.service.CardService;
import xyz.alexandrit.bankapidemo.utils.CardNumberGenerator;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;
    private final CardConverter cardConverter;
    private final CardNumberGenerator cardNumberGenerator;


    public CardResponseDTO createCard(CreateCardRequestDTO dto) {
        Card card = cardConverter.toEntity(dto);
        card.setCardNumber(cardNumberGenerator.generateUniqueCardNumber());
        return cardConverter.toDto(cardRepository.save(card));
    }

    public CardResponseDTO getCard(String cardNumber) {
        return cardConverter.toDto(getCardOrThrow(cardNumber));
    }

    public void deleteCard(String cardNumber) {
        cardRepository.deleteById(cardNumber);
    }

    @Override
    public List<CardResponseDTO> getAllCards(String cardNumber, int page, int pageSize) {
        return cardRepository.findAll(PageRequest.of(page, pageSize)).stream(card -> cardConverter.toDto(card));
    }

    @Transactional
    public CardResponseDTO updateCard(String cardNumber, CreateCardRequestDTO dto) {
        Card card = getCardOrThrow(cardNumber);
        card.setStatus(dto.getCardStatus());
        card.setBalance(dto.getBalance());
        return cardConverter.toDto(cardRepository.save(card));
    }

    public Card getCardOrThrow(String cardNumber) {
        return cardRepository.findById(cardNumber)
                .orElseThrow(() -> new IllegalArgumentException("Карта не найдена"));
    }
}