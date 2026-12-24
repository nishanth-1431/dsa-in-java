
/*
    LeetCode 319. Bulb Switcher
    Difficulty : Medium
    Topic      : Math, Number Theory
    Link       : https://leetcode.com/problems/bulb-switcher/

    -----------------------------------------------------------

    Problem:
        There are n bulbs that are initially off.

        In the first round, toggle every bulb.
        In the second round, toggle every second bulb.
        In the third round, toggle every third bulb.
        Continue until round n.

        Return the number of bulbs that remain on after
        all n rounds.

    Example 1:
        Input : n = 3
        Output: 1

    Example 2:
        Input : n = 0
        Output: 0

    -----------------------------------------------------------

    Approach:
        1. A bulb is toggled once for every divisor of its
           position.
        2. Most numbers have an even number of divisors,
           so their bulbs turn off.
        3. Perfect squares have an odd number of divisors,
           so their bulbs remain on.
        4. Count the perfect squares from 1 to n.
        5. The number of perfect squares is floor(sqrt(n)).

    Complexity:
        Time  : O(1)
        Space : O(1)

    Notes:
        - Uses a mathematical observation.
        - Avoids simulating all n rounds.
        - Only perfect-square positions remain on.
*/

class Solution {
    public int bulbSwitch(int n) {
        return (int)Math.sqrt(n);
    }
}
