
/*
    LeetCode 643. Maximum Average Subarray I
    Difficulty : Easy
    Topic      : Sliding Window
    Link       : https://leetcode.com/problems/maximum-average-subarray-i/

    -----------------------------------------------------------

    Problem:
        Given an integer array nums and an integer k,
        find the contiguous subarray of length k that has
        the maximum average value.

        Return the maximum average.

    Example 1:
        Input : nums = [1,12,-5,-6,50,3], k = 4
        Output: 12.75

    Example 2:
        Input : nums = [5], k = 1
        Output: 5.0

    -----------------------------------------------------------

    Approach:
        1. Calculate the sum of the first k elements.
        2. Store this sum as the initial maximum sum.
        3. Slide the window by adding the incoming element
           and removing the outgoing element.
        4. Update the maximum sum whenever a larger sum
           is found.
        5. Divide the maximum sum by k to get the average.

    Complexity:
        Time  : O(n)
        Space : O(1)

    Notes:
        - Uses Fixed-Size Sliding Window.
        - Avoids recalculating the entire window sum.
        - No additional array is required.
*/

class Solution {
    public double findMaxAverage(int[] nums, int k) {

        double maxSum = 0;
        double windowSum = 0;

        for(int i = 0; i < k; i++){
            windowSum += nums[i];
        }

        maxSum = windowSum;

        for(int i = k; i < nums.length; i++){
            windowSum += nums[i] - nums[i-k];

            if(windowSum > maxSum){
                maxSum = windowSum;
            }
        }

        return maxSum / k;
    }
}
