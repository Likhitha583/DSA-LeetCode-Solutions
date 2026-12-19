class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0, j = 0, k = 0;
        while (i < s.length() && j < words.length) {
            k = 0;
            while (k < words[j].length() && i < s.length()) {
                if (words[j].charAt(k) != s.charAt(i))
                    return false;
                i++;
                k++;
            }
            j++;
        }
        return i == s.length() && k == words[j - 1].length();
    }
}

// Problem: Check If String Is a Prefix of Array
// Problem Link: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
// Approach: Traverse the words array and compare each word's characters with s sequentially. Return false if any character mismatches. After processing, check whether the entire string s is matched and the last word is completely consumed.
// Time Complexity: O(n + total characters in words processed).
// Space Complexity: O(1) auxiliary space.
