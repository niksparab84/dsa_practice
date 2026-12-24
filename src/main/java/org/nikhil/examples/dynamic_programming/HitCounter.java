package org.nikhil.examples.dynamic_programming;

/**
 * https://leetcode.com/problems/design-hit-counter/description/
 */
public class HitCounter {
    private static final int WINDOW = 300;
    private final int[] times = new int[WINDOW];
    private final int[] counts = new int[WINDOW];

    public HitCounter() {
    }

    public void hit(int timestamp) {
        int i = timestamp % WINDOW;
        if (times[i] != timestamp) {   // slot holds an expired second
            times[i] = timestamp;
            counts[i] = 0;
        }
        counts[i]++;
    }

    public int getHits(int timestamp) {
        int total = 0;
        for (int i = 0; i < WINDOW; i++) {
            if (timestamp - times[i] < WINDOW) {
                total += counts[i];
            }
        }
        return total;
    }
}
