package ru.liga.luhnservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.liga.luhnservice.service.LuhnService;

@RestController
@RequestMapping("/api/v1/luhn")
@RequiredArgsConstructor
public class LuhnController {

    private final LuhnService luhnService;

    @GetMapping
    public boolean luhnCheck(@RequestParam String cardNumber) {
        return luhnService.luhnCheck(cardNumber);
    }
}
