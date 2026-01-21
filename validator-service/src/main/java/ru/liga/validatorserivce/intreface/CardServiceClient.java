package ru.liga.validatorserivce.intreface;

import org.springframework.web.service.annotation.GetExchange;
import java.util.List;

public interface CardServiceClient {
    @GetExchange("/api/v1/cards")
    List<String> findAllCards();
}
