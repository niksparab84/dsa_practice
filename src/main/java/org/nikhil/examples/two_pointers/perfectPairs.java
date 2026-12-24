package org.nikhil.examples.two_pointers;

import java.util.Arrays;

/**
 * https://leetcode.com/problems/number-of-perfect-pairs/description/
 *
 */
public class perfectPairs {

    public long perfectPairs(int[] nums) {
        int n = nums.length;
        int[] v = new int[n];
        for (int i = 0; i < n; i++) {
            v[i] = Math.abs(nums[i]);
        }
        Arrays.sort(v);

        long count = 0;
        int right = 0;
        for (int left = 0; left < n; left++) {
            while (right < n && v[right] <= 2L * v[left]) {
                right++;
            }
            // v[left+1 .. right-1] can all pair with v[left]
            count += Math.max(0, right - left - 1);
        }
        return count;
    }
}
