package xyz.alexandrit.bankapidemo.service;

import xyz.alexandrit.bankapidemo.dto.CardResponseDTO;
import xyz.alexandrit.bankapidemo.dto.CreateCardRequestDTO;

import java.util.List;

public interface CardService {
    CardResponseDTO createCard(CreateCardRequestDTO request);

    CardResponseDTO getCard(String cardNumber);

    CardResponseDTO updateCard(String cardNumber, CreateCardRequestDTO request);

    void deleteCard(String cardNumber);

    List<CardResponseDTO> getAllCards(String cardNumber, int page, int pageSize);
}
