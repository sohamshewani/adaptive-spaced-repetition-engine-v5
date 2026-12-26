package com.example.engine;

import static org.junit.Assert.*;
import java.util.List;
import java.util.Map;
import org.junit.Test;

public class CardManagerTest {
    @Test
    public void testCardAdditionAndRemoval() throws Exception {
        CardManager cardManager = new CardManager();
        String userId1 = "user1";
        String userId2 = "user2";
        Long cardId1 = 1L;
        Long cardId2 = 2L;

        List<Card> userCards1 = cardManager.getCardsForUser(userId1);
        assertTrue(userCards1.isEmpty());

        Card card1 = new Card();
        Card card2 = new Card();
        cardManager.addCard(userId1, card1);
        cardManager.addCard(userId1, card2);

        userCards1 = cardManager.getCardsForUser(userId1);
        assertEquals(2, userCards1.size());

        List<Card> userCards2 = cardManager.getCardsForUser(userId2);
        assertTrue(userCards2.isEmpty());

        Card removedCard = new Card();
        cardManager.addCard(userId2, removedCard);
        cardManager.removeCard(userId2, removedCard);

        userCards2 = cardManager.getCardsForUser(userId2);
        assertTrue(userCards2.isEmpty());
    }
}