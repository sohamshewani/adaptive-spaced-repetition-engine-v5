package com.example.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CardManager {
    private final Map<String, List<Card>> userIdToCards = new ConcurrentHashMap<>();
    private final Map<Long, Card> cardIdToCard = new ConcurrentHashMap<>();

    public void addCard(String userId, Card card) {
        if (!userIdToCards.containsKey(userId)) {
            userIdToCards.put(userId, new ArrayList<>());
        }
        List<Card> userCards = userIdToCards.get(userId);
        userCards.add(card);
        cardIdToCard.put(card.getId(), card);
    }

    public void removeCard(String userId, Card card) {
        if (userIdToCards.containsKey(userId)) {
            userIdToCards.get(userId).remove(card);
        }
        cardIdToCard.remove(card.getId());
    }

    public List<Card> getCardsForUser(String userId) {
        return userIdToCards.getOrDefault(userId, new ArrayList<>());
    }

    public Card getCardById(Long id) {
        return cardIdToCard.get(id);
    }

    private static class Card {
        private final Long id;
        // Other fields and methods for the card can be added here

        public Card() {
            this.id = System.currentTimeMillis();
        }
    }
}