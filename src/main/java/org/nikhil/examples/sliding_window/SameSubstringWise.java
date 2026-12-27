package org.nikhil.examples.sliding_window;

/**
 * https://www.geeksforgeeks.org/dsa/longest-equal-substring-with-cost-less-than-k/
 * Asked in Wise Technologies - 1st HackerRank coding round
 */
public class SameSubstringWise {

    public static int maxLen(String s1, String s2, int K)
    {
        int n = s1.length();

        int[] prefix = new int[n + 1];
        int sol = 0;

        // Build prefix cost array
        for (int i = 1; i <= n; i++)
        {
            prefix[i] = prefix[i - 1] +
                    Math.abs(s1.charAt(i - 1) - s2.charAt(i - 1));
        }

        int j = 0;

        for (int i = 1; i <= n; i++)
        {
            while ((prefix[i] - prefix[j]) > K)
            {
                j++;
            }

            // Update maximum length
            sol = Math.max(sol, i - j);
        }

        return sol;
    }

    public static void main(String[] args)
    {
        String s1 = "abcd", s2 = "bcde";
        int K = 3;

        System.out.print(maxLen(s1, s2, K));
    }
}


