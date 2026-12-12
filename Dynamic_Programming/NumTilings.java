class Solution {
    final long mod = 1000000007;
    public int numTilings(int n) {
        int dp[] = new int[n + 1];
        if (n == 1 || n == 2)
            return n;
        if (n == 3)
            return 5;
        dp[1] = 1;
        dp[2] = 2;
        dp[3] = 5;
        for (int i = 4; i <= n; i++) {
            dp[i] = (int) ((dp[i - 3] + 2L * dp[i - 1]) % mod);
        }
        return dp[n];
    }
}

// Problem: Domino and Tromino Tiling
// Problem Link: https://leetcode.com/problems/domino-and-tromino-tiling/
// Approach: Use dynamic programming with the recurrence: dp[i] = dp[i - 3] + 2L * dp[i - 1]. Initialize the base cases dp[1] = 1, dp[2] = 2, and dp[3] = 5, then calculate the number of tilings for each value up to n.
// Time Complexity: O(n)
// Space Complexity: O(n) (DP array).
