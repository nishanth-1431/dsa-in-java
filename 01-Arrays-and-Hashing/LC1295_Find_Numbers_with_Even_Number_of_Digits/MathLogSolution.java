
/*
    LeetCode 1295. Find Numbers with Even Number of Digits
    Difficulty : Easy
    Topic      : Arrays, Math
    Link       : https://leetcode.com/problems/find-numbers-with-even-number-of-digits/

    -----------------------------------------------------------

    Problem:
        Given an array nums of integers, return how many of them
        contain an even number of digits.

    Example 1:
        Input : nums = [12,345,2,6,7896]
        Output: 2

    Example 2:
        Input : nums = [555,901,482,1771]
        Output: 1

    -----------------------------------------------------------

    Approach:
        1. Initialize a variable count to 0.
        2. Traverse the array using a for-each loop.
        3. Calculate the number of digits using Math.log10().
        4. Check whether the digit count is even using bitwise AND.
        5. If the digit count is even, increment count.
        6. Return count.

    Complexity:
        Time  : O(n)
        Space : O(1)

    Notes:
        - Math Logarithm Solution.
        - Uses Math.log10() to calculate the number of digits.
        - Uses Bitwise AND (&) to check even digit count.
        - Each array element is processed only once.
*/

class Solution {

    public int findNumbers(int[] nums) {
        int count = 0;
        for (int x : nums) {
            int digit = (int) Math.log10(x) + 1;
            if ((digit & 1) == 0) {
                count++;
            }
        }
        return count;
    }
}
