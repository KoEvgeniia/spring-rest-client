package ru.liga.validatorserivce.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.liga.validatorserivce.intreface.CardServiceClient;
import ru.liga.validatorserivce.intreface.LuhnServiceClient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CardValidatorService {
    private final CardServiceClient cardServiceClient;
    private final LuhnServiceClient luhnServiceClient;

    public Map<String, Boolean> validateAll() {
        List<String> cards = cardServiceClient.findAllCards();
        Map<String, Boolean> validatedCards = new HashMap<>();
        for (String card : cards) {
            validatedCards.put(card, luhnServiceClient.luhnCheck(card));
        }
        return validatedCards;
    }
}
