package ru.liga.validatorserivce.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.liga.validatorserivce.service.CardValidatorService;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/validate")
@RequiredArgsConstructor
public class ValidatorController {

    private final CardValidatorService cardValidatorService;

    @GetMapping
    public Map<String, Boolean> validateAll() {
        return cardValidatorService.validateAll();
    }
}
