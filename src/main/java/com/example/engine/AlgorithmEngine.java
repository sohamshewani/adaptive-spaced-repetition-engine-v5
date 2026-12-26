package com.example.engine;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class AlgorithmEngine {
    private final Map<String, List<Integer>> userToIncorrectCount = new ConcurrentHashMap<>();
    private final Algorithm algoritm = new LeitnerAlgorithm();

    public void processUserInteraction(String userId) {
        if (!userToIncorrectCount.containsKey(userId)) {
            userToIncorrectCount.put(userId, new ArrayList<>());
        }
        List<Integer> incorrectCountList = userToIncorrectCount.get(userId);
        incorrectCountList.add(0); // Simulate an incorrect answer
    }

    public long getNextReviewTime(String userId, Card card) {
        if (userToIncorrectCount.containsKey(userId)) {
            return algoritm.nextReviewTime(userToIncorrectCount.get(userId), card.getIncorrectAnswerCount());
        }
        return 0L;
    }
}
class LeitnerAlgorithm {
    public long nextReviewTime(List<Integer> incorrectCountList, int currentIncorrectCount) {
        if (incorrectCountList.size() < currentIncorrectCount + 1) {
            for (int i = 0; i < currentIncorrectCount; i++) {
                incorrectCountList.add(3600); // Simulate time in seconds
            }
        }
        return incorrectCountList.get(currentIncorrectCount);
    }
}