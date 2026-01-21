package ru.liga.validatorserivce.intreface;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;

public interface LuhnServiceClient {
    @GetExchange("/api/v1/luhn")
    boolean luhnCheck(@RequestParam String cardNumber);
}
