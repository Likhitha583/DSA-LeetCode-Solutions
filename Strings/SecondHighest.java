class Solution {
    public int secondHighest(String s) {
        int max = -1, smax = -1;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                int d = ch - '0';
                if (max < d) {
                    smax = max;
                    max = d;
                } else if (max > d && smax < d)
                    smax = d;
            }
        }
        return smax;
    }
}

// Problem: Second Largest Digit in a String
// Problem Link: https://leetcode.com/problems/second-largest-digit-in-a-string/
// Approach: Traverse the string and consider only digits. Maintain the largest (max) and second-largest distinct (smax) digits. Update both whenever a larger digit is found.
// Time Complexity: O(N), where  is the string length.
// Space Complexity: O(1), using only two variables.
