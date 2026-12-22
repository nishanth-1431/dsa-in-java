
/*
    LeetCode 905. Sort Array By Parity
    Difficulty : Easy
    Topic      : Array, Partitioning
    Link       : https://leetcode.com/problems/sort-array-by-parity/

    -----------------------------------------------------------

    Problem:
        Given an integer array nums, move all even integers
        to the beginning of the array followed by all odd
        integers.

        Return any array that satisfies this condition.

    Example 1:
        Input : nums = [3,1,2,4]
        Output: [2,4,3,1]

    Example 2:
        Input : nums = [0]
        Output: [0]

    -----------------------------------------------------------

    Approach:
        1. Create an output array of the same size.
        2. Traverse the input array and place all even
           numbers at the beginning.
        3. Traverse the input array again and place all
           odd numbers after the even numbers.
        4. Return the output array.

    Complexity:
        Time  : O(n)
        Space : O(n)

    Notes:
        - Uses Two-Pass Partitioning.
        - Maintains the relative order within even and odd
          elements.
        - Uses an additional output array.
*/

class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int[] output = new int[nums.length];
        int count = 0;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] % 2 == 0){
                output[count] = nums[i];
                count++;
            }
        }
        for(int i = 0; i < nums.length; i++){
            if(nums[i] % 2 != 0){
                output[count] = nums[i];
                count++;
            }
        }
        return output;
    }
}
