class Solution {
    public int tribonacci(int n) {
        int t0 = 0, t1 = 1, t2 = 1, res = 1;
        if (n == 0 || n == 1)
            return n;
        if (n == 2)
            return 1;
        for (int i = 3; i <= n; i++) {
            res = t0 + t1 + t2;
            t0 = t1;
            t1 = t2;
            t2 = res;
        }
        return res;
    }
}

// Problem: N-th Tribonacci Number
// Problem Link: https://leetcode.com/problems/n-th-tribonacci-number/
// Approach: Use an iterative dynamic programming approach with three variables to store the previous three Tribonacci numbers. Calculate the next number as their sum and update the variables until reaching n.
// Time Complexity: O(n)
// Space Complexity: O(1)
