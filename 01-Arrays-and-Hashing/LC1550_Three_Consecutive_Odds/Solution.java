
/*
    LeetCode 1550. Three Consecutive Odds
    Difficulty : Easy
    Topic      : Array
    Link       : https://leetcode.com/problems/three-consecutive-odds/

    -----------------------------------------------------------

    Problem:
        Given an integer array arr, return true if there are
        three consecutive odd numbers in the array.
        Otherwise, return false.

    Example 1:
        Input : arr = [2,6,4,1]
        Output: false

    Example 2:
        Input : arr = [1,2,34,3,4,5,7,23,12]
        Output: true

    -----------------------------------------------------------

    Approach:
        1. Initialize a streak counter to 0.
        2. Traverse the array.
        3. Check whether the current number is odd using
           the bitwise AND operator (&).
        4. If odd, increment the streak.
        5. If streak reaches 3, return true.
        6. If even, reset the streak to 0.
        7. If traversal completes, return false.

    Complexity:
        Time  : O(n)
        Space : O(1)

    Notes:
        - Uses a single traversal.
        - No additional data structures required.
        - Bitwise AND checks odd numbers efficiently.
*/

class Solution {
    public boolean threeConsecutiveOdds(int[] arr) {
        int streak = 0;
        for(int i = 0; i < arr.length; i++){
            if((arr[i] & 1) != 0){
                streak++;

                if(streak == 3){
                    return true;
                }
            }
            else{
                streak = 0;
            }
        }
        return false;
    }
}
