package com.example.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UserManager {
    private final Map<String, User> users = new ConcurrentHashMap<>();

    public void addUser(String userId) {
        users.put(userId, new User());
    }

    public void removeUser(String userId) {
        users.remove(userId);
    }

    public User getUser(String userId) {
        return users.getOrDefault(userId, null);
    }

    public boolean containsUser(String userId) {
        return users.containsKey(userId);
    }

    private static class User {
        // User-specific data can be added here
    }
}