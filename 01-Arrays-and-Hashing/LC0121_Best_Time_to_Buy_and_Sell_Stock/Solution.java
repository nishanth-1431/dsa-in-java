
/*
    LeetCode 121. Best Time to Buy and Sell Stock
    Difficulty : Easy
    Topic      : Array, Greedy
    Link       : https://leetcode.com/problems/best-time-to-buy-and-sell-stock/

    -----------------------------------------------------------

    Problem:
        Given an array prices where prices[i] represents the
        price of a stock on the ith day, choose one day to buy
        and a different day in the future to sell.

        Return the maximum profit possible.
        If no profit is possible, return 0.

    Example 1:
        Input : prices = [7,1,5,3,6,4]
        Output: 5

    Example 2:
        Input : prices = [7,6,4,3,1]
        Output: 0

    -----------------------------------------------------------

    Approach:
        1. Initialize buyPrice with Integer.MAX_VALUE.
        2. Traverse the prices array.
        3. Update buyPrice whenever a lower price is found.
        4. Calculate current profit using the current price
           minus the minimum buying price.
        5. Update maxProfit whenever a higher profit is found.
        6. Return maxProfit.

    Complexity:
        Time  : O(n)
        Space : O(1)

    Notes:
        - Uses a One-Pass Greedy Approach.
        - Tracks the minimum buying price so far.
        - No additional data structures required.
*/

class Solution {
    public int maxProfit(int[] prices) {
        int buyPrice = Integer.MAX_VALUE;
        int currentProfit = 0;
        int maxProfit = 0;

        for(int i = 0; i < prices.length; i++){
            buyPrice = Math.min(buyPrice, prices[i]);
            currentProfit = prices[i] - buyPrice;
            maxProfit = Math.max(currentProfit, maxProfit);
        }

        return maxProfit;
    }
}
