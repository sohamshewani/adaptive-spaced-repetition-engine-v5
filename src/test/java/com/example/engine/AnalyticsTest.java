package com.example.engine;

import static org.junit.Assert.*;
import java.util.Map;
import org.junit.Test;

public class AnalyticsTest {
    @Test
    public void testUserInteractionRecord() throws Exception {
        Analytics analytics = new Analytics();
        String userId1 = "user1";

        assertFalse(analytics.userToRecords.containsKey(userId1));

        analytics.recordUserInteraction(userId1);
        assertTrue(analytics.userToRecords.containsKey(userId1));

        UserInteractionRecord record = analytics.userToRecords.get(userId1);
        assertEquals(1, record.interactionCount);
    }
}