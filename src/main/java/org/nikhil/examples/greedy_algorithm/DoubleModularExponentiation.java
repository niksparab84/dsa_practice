package org.nikhil.examples.greedy_algorithm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * https://leetcode.com/problems/double-modular-exponentiation/description/
 * You are given a 0-indexed 2D array variables where variables[i] = [ai, bi, ci, mi], and an integer target.
 * An index i is good if the following formula holds:
 * 0 <= i < variables.length
 * ((ai^bi % 10)^ci) % mi == target
 * Return an array consisting of good indices in any order.
 *
 * Example 1:
 * Input:
 * int[][] variables = new int[][]{{2, 3, 3, 10}, {3, 3, 3, 1}, {6, 1, 1, 4}};
 * int target = 2;
 * Output: [0,2]
 * Explanation: For each index i in the variables array:
 * 1) For the index 0, variables[0] = [2,3,3,10], (23 % 10)3 % 10 = 2.
 * 2) For the index 1, variables[1] = [3,3,3,1], (33 % 10)3 % 1 = 0.
 * 3) For the index 2, variables[2] = [6,1,1,4], (61 % 10)1 % 4 = 2.
 * Therefore we return [0,2] as the answer.
 *
 * Example 2:
 * Input:
 * int[][] variables = new int[][]{{39, 3, 1000, 1000}};
 * int target = 17;
 * Output: []
 * Explanation: For each index i in the variables array:
 * 1) For the index 0, variables[0] = [39,3,1000,1000], (393 % 10)1000 % 1000 = 1.
 * Therefore we return [] as the answer.
 *
 * Constraints:
 * 1 <= variables.length <= 100
 * variables[i] == [ai, bi, ci, mi]
 * 1 <= ai, bi, ci, mi <= 10^3
 * range of long is sufficient to store the intermediate results of the calculations.
 * 0 <= target <= 10^3
 */

public class DoubleModularExponentiation {

    public static List<Integer> getGoodIndices(int[][] variables, int target) {
        List<Integer> goodIndices = new ArrayList<>();

        for (int i = 0; i < variables.length; i++) {
            int ai = variables[i][0];
            int bi = variables[i][1];
            int ci = variables[i][2];
            int mi = variables[i][3];

            // Calculate (ai^bi % 10)
            //long base = (long) Math.pow(ai, bi);
            long firstMod = modularExponentiation(ai, bi, 10);

            // Calculate ((ai^bi % 10)^ci % mi)
            long result = modularExponentiation(firstMod, ci, mi);

            if (result == target) {
                goodIndices.add(i);
            }
        }

        return goodIndices;
    }

    private static long modularExponentiation(long base, int exponent, int modulus) {
        long result = 1;
        base %= modulus;

        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result = (result * base) % modulus;
            }
            base = (base * base) % modulus;
            exponent >>= 1;
        }

        return result;
    }

    public static void main(String[] args) {
        int[][] variables = new int[][]{{2, 3, 3, 10}, {3, 3, 3, 1}, {6, 1, 1, 4}};
        int target = 2;
        List<Integer> goodIndices = getGoodIndices(variables, target);
        System.out.println("Good Indices: " + goodIndices);

        int[][] variables2 = new int[][]{{39, 3, 1000, 1000}};
        int target2 = 17;
        List<Integer> goodIndices2 = getGoodIndices(variables2, target2);
        System.out.println("Good Indices: " + goodIndices2);

        int[][] variables3 = new int[][]{{30,5,43,2},{15,50,35,41},{45,34,41,32},{14,37,33,13},{6,8,1,53},{37,1,12,52},{42,37,2,52},{9,2,15,3},{31,12,21,24},{52,24,6,12},{51,35,21,52},{30,18,10,2},{27,31,50,27},{29,25,26,32},{15,38,43,17},{22,12,16,43},{48,9,15,6},{41,26,22,21},{41,49,52,26},{53,38,9,33}};
        int target3 = 1;
        List<Integer> goodIndices3 = getGoodIndices(variables3, target3);
        List<Integer> expected3 = Arrays.asList(5, 7, 8, 10, 17, 18);
        System.out.println("Good Indices: " + goodIndices3);
        System.out.println("Expected Indices: " + expected3);
        System.out.println("Test Passed: " + goodIndices3.equals(expected3));
    }
}
