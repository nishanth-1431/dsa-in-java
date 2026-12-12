
/*
    LeetCode 242. Valid Anagram
    Difficulty : Easy
    Topic      : Arrays, Hash Table, Strings
    Link       : https://leetcode.com/problems/valid-anagram/

    -----------------------------------------------------------

    Problem:
        Given two strings s and t, return true if t is an
        anagram of s, and false otherwise.

    Example 1:
        Input : s = "anagram", t = "nagaram"
        Output: true

    Example 2:
        Input : s = "rat", t = "car"
        Output: false

    -----------------------------------------------------------

    Approach:
        1. Check whether both strings have equal lengths.
        2. Create an integer frequency array of size 26.
        3. Traverse both strings simultaneously.
        4. Increment the frequency of each character in s.
        5. Decrement the frequency of each character in t.
        6. Traverse the frequency array.
        7. If any frequency is not zero, return false.
        8. Otherwise, return true.

    Complexity:
        Time  : O(n)
        Space : O(1)

    Notes:
        - Optimal Solution.
        - Uses Frequency Array for character counting.
        - Supports lowercase English alphabets.
        - Avoids sorting and HashMap.
        - Each character is processed only once.
*/

class Solution {

    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

        for (int num : freq) {
            if (num != 0) {
                return false;
            }
        }

        return true;
    }
}
class FrequencyArraySolution{
    
}
