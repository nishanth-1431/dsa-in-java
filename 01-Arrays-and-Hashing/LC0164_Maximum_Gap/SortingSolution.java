/*
    LeetCode 164. Maximum Gap
    Difficulty : Medium
    Topic      : Array, Sorting
    Link       : https://leetcode.com/problems/maximum-gap/

    -----------------------------------------------------------

    Problem:
        Given an integer array nums, return the maximum
        difference between two successive elements in its
        sorted form.

        If the array contains fewer than two elements,
        return 0.

    Example 1:
        Input : nums = [3,6,9,1]
        Output: 3

    Example 2:
        Input : nums = [10]
        Output: 0

    -----------------------------------------------------------

    Approach:
        1. Sort the array in ascending order.
        2. Initialize max to 0.
        3. Traverse the sorted array from index 1.
        4. Calculate the difference between consecutive
           elements.
        5. Update max whenever a larger difference is found.
        6. Return max.

    Complexity:
        Time  : O(n log n)
        Space : Depends on sorting implementation.

    Notes:
        - Uses the built-in Arrays.sort() method.
        - Sorting places consecutive elements together.
        - Linear traversal finds the maximum adjacent gap.
*/

import java.util.Arrays;

class Solution {
    public int maximumGap(int[] nums) {
        int max = 0;
        int k = 0;
        Arrays.sort(nums);
        for(int i = 1; i < nums.length; i++){
            max = Math.max(max, nums[i] - nums[k]);
            k++;
        }
        return max;
    }
}
