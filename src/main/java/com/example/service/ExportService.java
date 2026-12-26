package com.example.service;

import java.util.List;
import java.io.FileWriter;
import java.io.IOException;
import com.example.engine.CardManager;

public class ExportService {
    public void exportToMarkdown(CardManager cardManager, String filePath) throws IOException {
        List<Card> cards = cardManager.getCardsForAllUsers();
        try (FileWriter writer = new FileWriter(filePath)) {
            for (Card card : cards) {
                writer.write("- [ ] " + card.getQuestion() + "\n");
            }
        }
    }
}
