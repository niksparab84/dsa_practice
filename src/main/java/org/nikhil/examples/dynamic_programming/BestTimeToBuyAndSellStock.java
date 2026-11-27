package org.nikhil.examples.dynamic_programming;

public class BestTimeToBuyAndSellStock {

    public static int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }

        int minPrice = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else {
                maxProfit = Math.max(maxProfit, prices[i] - minPrice);
            }
        }

        System.out.println("minPrice | Buy price => " + minPrice);
        System.out.println("maxPrice | Sell price => " + (minPrice + maxProfit));
        System.out.println("maxProfit => " + maxProfit);
        return maxProfit;
    }

    public static void main(String[] args) {
        int[] prices1 = {7, 1, 5, 3, 6, 4};
        int profit1 = maxProfit(prices1);
        System.out.println("Maximum Profit: " + profit1);

        int[] prices2 = {7, 6, 4, 3, 1};
        int profit2 = maxProfit(prices2);
        System.out.println("Maximum Profit: " + profit2);
    }

    // Time Complexity: O(n), where n is the number of days (length of the prices array).
    // We traverse the array once to find the minimum price and calculate the maximum profit.
    // Space Complexity: O(1), as we are using a constant amount of extra space
    // Solution: https://www.hellointerview.com/learn/code/dynamic-programming/best-time-to-buy-and-sell-stock
    // Approach: We can solve this problem in a single pass through the array. We keep track of the minimum price seen so far and
    // calculate the potential profit at each step. If the current price is lower than the minimum price, we update the minimum price.
    // Otherwise, we calculate the profit by subtracting the minimum price from the current price and update the maximum profit if this
    // profit is greater than the previously recorded maximum profit.
    // This approach ensures that we always buy at the lowest price and sell at the highest price after that, yielding the maximum profit possible.
}
