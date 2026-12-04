class Solution {
    public int maxFreqSum(String s) {
        int maxv = 0, maxc = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
            if ("aeiou".indexOf(ch) != -1)
                maxv = Math.max(maxv, map.get(ch));
            else
                maxc = Math.max(maxc, map.get(ch));
        }
        return maxv + maxc;
    }
}

// Problem: Find Most Frequent Vowel and Consonant
// Problem Link: https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/
// Approach: Use a HashMap to count the frequency of each character. Check whether each character is a vowel or consonant and maintain the maximum frequency separately for both. Return the sum of the maximum vowel and consonant frequencies.
// Time Complexity: O(n)
// Space Complexity: O(1) — at most 26 lowercase English letters are stored.
