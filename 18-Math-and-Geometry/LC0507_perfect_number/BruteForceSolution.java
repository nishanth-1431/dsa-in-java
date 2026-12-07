
/*
    LeetCode 507. Perfect Number
    Difficulty : Easy
    Topic      : Math
    Link       : https://leetcode.com/problems/perfect-number/

    -----------------------------------------------------------

    Problem:
        A perfect number is a positive integer that is equal to
        the sum of its positive divisors, excluding the number itself.

    Example 1:
        Input: num = 28
        Output: true
        Explanation: 1 + 2 + 4 + 7 + 14 = 28.

    Example 2:
        Input: num = 7
        Output: false

    -----------------------------------------------------------

    Approach:
    1. Initialize a variable sum to 0.
    2. Iterate from 1 to num - 1.
    3. Check whether each number divides num completely.
    4. If it is a divisor, add it to sum.
    5. Compare sum with num and return the result.

    Complexity:
        Time  : O(n)
        Space : O(1)

    Notes:
    - Brute Force Solution.
    - Uses a loop to find all proper divisors.
    -----------------------------------------------------------
*/

class Solution {
    public boolean checkPerfectNumber(int num) {
        int sum = 0 ;
        for(int i = 1; i<num; i++ ){
            if(num%i==0){
                sum+=i;
            }
        }
        return sum==num;
    }
}

public class BruteForceSolution {
    
}
