package com.example.engine;

import static org.junit.Assert.*;
import java.util.List;
import java.util.Map;
import org.junit.Test;

public class AlgorithmEngineTest {
    @Test
    public void testNextReviewTimeCalculation() throws Exception {
        AlgorithmEngine algorithmEngine = new AlgorithmEngine();
        String userId1 = "user1";

        algorithmEngine.processUserInteraction(userId1);
        long nextReviewTime = algorithmEngine.getNextReviewTime(userId1, new Card());
        assertTrue(nextReviewTime > 0);
    }
}