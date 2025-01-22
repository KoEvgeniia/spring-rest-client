package ru.liga.cardservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.liga.cardservice.repository.CardMemoryRepository;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardMemoryRepository cardMemoryRepository;

    @GetMapping
    public List<String> findAllCards() {
        return cardMemoryRepository.findAll();
    }
}
