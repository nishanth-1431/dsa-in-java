
/*
    LeetCode 1480. Running Sum of 1D Array
    Difficulty : Easy
    Topic      : Arrays, Prefix Sum
    Link       : https://leetcode.com/problems/running-sum-of-1d-array/

    -----------------------------------------------------------

    Problem:
        Given an array nums, define the running sum of the array
        as runningSum[i] = sum(nums[0] ... nums[i]).

        Return the running sum of nums.

    Example 1:
        Input : nums = [1,2,3,4]
        Output: [1,3,6,10]

    Example 2:
        Input : nums = [1,1,1,1,1]
        Output: [1,2,3,4,5]

    Example 3:
        Input : nums = [3,1,2,10,1]
        Output: [3,4,6,16,17]

    -----------------------------------------------------------

    Approach:
        1. Create an output array of the same length as nums.
        2. Initialize a variable count to 0.
        3. Traverse the input array using a for loop.
        4. Add the current element to count.
        5. Store count in the corresponding output index.
        6. Return the output array.

    Complexity:
        Time  : O(n)
        Space : O(n)

    Notes:
        - Prefix Sum Solution.
        - Uses an additional array to store the running sum.
        - Each element is processed only once.
        - No built-in methods used.
*/

class Solution {
    public int[] runningSum(int[] nums) {
        int[] output = new int[nums.length];
        int count = 0 ; 
        for(int i = 0 ; i < nums.length ; i++ ){
            count += nums[i];
            output[i] = count;
        }
        return output;
        
    }
}
