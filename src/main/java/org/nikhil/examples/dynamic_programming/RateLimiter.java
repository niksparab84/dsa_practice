package org.nikhil.examples.dynamic_programming;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 */
public class RateLimiter {

    public static List<Boolean> rateLimit(List<String> users, List<Integer> timestamps, int limit, int window) {
        List<Boolean> result = new ArrayList<>(users.size());
        // Map each user to a queue of timestamps of their ACCEPTED requests
        Map<String, Deque<Integer>> userLogs = new HashMap<>();

        for (int i = 0; i < users.size(); i++) {
            String user = users.get(i);
            int currentTime = timestamps.get(i);

            userLogs.putIfAbsent(user, new ArrayDeque<>());
            Deque<Integer> q = userLogs.get(user);

            // Remove timestamps that have fallen outside the current sliding window.
            // Note: Use `<= currentTime - window` if window is (t - window, t]
            // Use `< currentTime - window` if window is [t - window, t]
            while (!q.isEmpty() && q.peekFirst() <= currentTime - window) {
                q.pollFirst();
            }

            if (q.size() < limit) {
                q.addLast(currentTime);
                result.add(true);
            } else {
                result.add(false);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        List<String> users = Arrays.asList("u1", "u1", "u1", "u2", "u1");
        List<Integer> timestamps = Arrays.asList(1, 2, 3, 3, 6);
        int limit = 2; // Max 2 requests
        int window = 5; // Per 5-second window

        System.out.println(rateLimit(users, timestamps, limit, window));
        // Output: [true, true, false, true, true]
    }
}
