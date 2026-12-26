package com.example.engine;

import static org.junit.Assert.*;
import java.util.Map;
import org.junit.Test;

public class UserManagerTest {
    @Test
    public void testUserAdditionAndRemoval() throws Exception {
        UserManager userManager = new UserManager();
        String userId1 = "user1";
        String userId2 = "user2";

        assertFalse(userManager.containsUser(userId1));
        assertFalse(userManager.containsUser(userId2));

        userManager.addUser(userId1);
        userManager.addUser(userId2);

        assertTrue(userManager.containsUser(userId1));
        assertTrue(userManager.containsUser(userId2));

        userManager.removeUser(userId1);
        userManager.removeUser(userId2);

        assertFalse(userManager.containsUser(userId1));
        assertFalse(userManager.containsUser(userId2));
    }
}