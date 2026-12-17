
/*
    LeetCode 2798. Number of Employees Who Met the Target
    Difficulty : Easy
    Topic      : Arrays
    Link       : https://leetcode.com/problems/number-of-employees-who-met-the-target/

    -----------------------------------------------------------

    Problem:
        Given an integer array hours representing the number of
        hours each employee worked and an integer target,
        return the number of employees who worked at least
        the target number of hours.

    Example 1:
        Input : hours = [0,1,2,3,4], target = 2
        Output: 3

    Example 2:
        Input : hours = [5,1,4,2,2], target = 6
        Output: 0

    -----------------------------------------------------------

    Approach:
        1. Initialize a variable count to 0.
        2. Traverse the hours array using a for loop.
        3. Check whether the current employee's hours are
           greater than or equal to the target.
        4. If the condition is satisfied, increment count.
        5. Return count after completing the traversal.

    Complexity:
        Time  : O(n)
        Space : O(1)

    Notes:
        - Single Pass Solution.
        - Uses a counter to track qualifying employees.
        - No additional data structures required.
        - Each element is checked only once.
*/

class Solution {

    public int numberOfEmployeesWhoMetTarget(int[] hours, int target) {

        int count = 0;

        for (int i = 0; i < hours.length; i++) {

            if (target <= hours[i]) {
                count++;
            }
        }

        return count;
    }
}
