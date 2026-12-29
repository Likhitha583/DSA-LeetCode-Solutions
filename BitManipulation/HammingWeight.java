class Solution {
    public int hammingWeight(int n) {
        int cnt = 0;
        while (n > 0) {
            cnt++;
            n = n & (n - 1);
        }
        return cnt;
    }
}

// Problem: Number of 1 Bits
// Problem Link: https://leetcode.com/problems/number-of-1-bits/
// Approach: Use Brian Kernighan's algorithm. The operation n & (n - 1) removes the rightmost set bit (1) from the number. Increment the counter for each set bit until n becomes zero.
// Time Complexity: O(k), where k is the number of set bits (worst case O(32) for a 32-bit integer).
// Space Complexity: O(1)
