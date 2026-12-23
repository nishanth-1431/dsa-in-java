
/*
    LeetCode 2108. Find First Palindromic String in the Array
    Difficulty : Easy
    Topic      : String, Two Pointers
    Link       : https://leetcode.com/problems/find-first-palindromic-string-in-the-array/

    -----------------------------------------------------------

    Problem:
        Given an array of strings words, return the first
        palindromic string in the array.

        If no palindrome exists, return an empty string "".

    Example 1:
        Input : words = ["abc","car","ada","racecar","cool"]
        Output: "ada"

    Example 2:
        Input : words = ["notapalindrome","racecar"]
        Output: "racecar"

    Example 3:
        Input : words = ["def","ghi"]
        Output: ""

    -----------------------------------------------------------

    Approach:
        1. Traverse the words array using an enhanced for loop.
        2. Pass each string to the isPalin() method.
        3. Initialize two pointers at the beginning and end.
        4. Compare characters at both pointers.
        5. If characters differ, return false.
        6. Move both pointers towards the center.
        7. If all characters match, return true.
        8. Return the first palindrome found.
        9. If no palindrome exists, return an empty string.

    Complexity:
        Time  : O(n * m)
        Space : O(1)

        n = Number of strings
        m = Maximum length of a string

    Notes:
        - Uses Two Pointers for palindrome checking.
        - Stops searching after finding the first palindrome.
        - Uses a separate helper method for readability.
*/

class Solution {
    public String firstPalindrome(String[] words) {
        for(String str : words){
            if(isPalin(str)){
                return str;
            }
        }
        return "";
    }
    private boolean isPalin(String str){
        int start = 0;
        int end = str.length() - 1;

        while(start <= end){
            if(str.charAt(start) != str.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
