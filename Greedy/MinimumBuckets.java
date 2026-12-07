class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length(), b = 0;
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) != 'H')
                continue;
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                b++;
                i += 2;
            } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.')
                b++;
            else
                return -1;
        }
        return b;
    }
}

// Problem: Minimum Number of Food Buckets to Feed the Hamsters
// Problem Link: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
// Approach: Use a greedy approach. Traverse the string and prioritize placing a bucket to the right of a hamster if the next position is empty (.). Skip the next two positions after placing it. Otherwise, use the left position if it is empty. If neither side is available, return -1.
// Time Complexity: O(n)
// Space Complexity: O(1)
