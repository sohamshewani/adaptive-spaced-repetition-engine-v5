package com.example.engine;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Analytics {
    private final Map<String, UserInteractionRecord> userToRecords = new ConcurrentHashMap<>();

    public void recordUserInteraction(String userId) {
        if (!userToRecords.containsKey(userId)) {
            userToRecords.put(userId, new UserInteractionRecord());
        }
        UserInteractionRecord record = userToRecords.get(userId);
        record.incrementInteractionCount();
    }

    private static class UserInteractionRecord {
        private int interactionCount;

        public void incrementInteractionCount() {
            this.interactionCount++;
        }
    }
}