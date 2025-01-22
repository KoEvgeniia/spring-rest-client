package ru.liga.cardservice.repository;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CardMemoryRepository {

    private final List<String> cards = List.of(
            "4000 0012 3456 7899",
            "5110 0001 3456 7579",
            "3782 8224 6310 005",
            "5610 5910 8101 8250",
            "3852 0000 0332 37",
            "6011 0009 9013 9424",
            "4000 0000 0000 0002",
            "5105 1051 0510 5100",
            "3714 4963 5400 001",
            "6011 0000 0000 0004",
            "4000 0000 0000 9995",
            "5115 1234 5678 9110",
            "3787 3456 7890 001",
            "6011 2345 6789 0123",
            "4000 0000 0000 0006"
    );

    public List<String> findAll() {
        return new ArrayList<>(cards);
    }
}
