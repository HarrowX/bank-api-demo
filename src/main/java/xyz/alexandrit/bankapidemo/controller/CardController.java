package xyz.alexandrit.bankapidemo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import xyz.alexandrit.bankapidemo.dto.CardResponseDTO;
import xyz.alexandrit.bankapidemo.dto.CreateCardRequestDTO;
import xyz.alexandrit.bankapidemo.service.CardService;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;


    @PostMapping
    @PreAuthorize("hasRole(ROLE_ADMIN)")
    public CardResponseDTO createCard(@RequestBody CreateCardRequestDTO request) {
        return cardService.createCard(request);
    }

    @GetMapping("/{cardNumber}")
    @PreAuthorize("hasRole(ROLE_ADMIN)")
    public CardResponseDTO getCard(@PathVariable String cardNumber) {
        return cardService.getCard(cardNumber);
    }

    @GetMapping("/{cardNumber}")
    @PreAuthorize("hasRole(ROLE_ADMIN)")
    public List<CardResponseDTO> getAllCards(@PathVariable String cardNumber, @RequestParam(required = true) Integer page, @RequestParam(required = true) Integer pageSize) {
        return cardService.getAllCards(cardNumber, page, pageSize);
    }


    @PutMapping("/{cardNumber}")
    @PreAuthorize("hasRole(ROLE_ADMIN)")
    public CardResponseDTO updateCard(@PathVariable String cardNumber,
                                      @RequestBody CreateCardRequestDTO request) {
        return cardService.updateCard(cardNumber, request);
    }

    @DeleteMapping("/{cardNumber}")
    @PreAuthorize("hasRole(ROLE_ADMIN)")
    public void deleteCard(@PathVariable String cardNumber) {
        cardService.deleteCard(cardNumber);
    }
}