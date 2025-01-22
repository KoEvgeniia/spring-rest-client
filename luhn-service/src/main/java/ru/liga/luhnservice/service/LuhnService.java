package ru.liga.luhnservice.service;

import org.springframework.stereotype.Service;

@Service
public class LuhnService {

    public boolean luhnCheck(String cardNumber) {
        cardNumber = cardNumber.replace(" ", "");

        int sum = 0;
        boolean alternate = false;

        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            char c = cardNumber.charAt(i);
            int digit = Character.getNumericValue(c);

            if (alternate) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }

            sum += digit;
            alternate = !alternate;
        }

        return (sum % 10 == 0);
    }
}
