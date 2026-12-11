class Solution {
    public void rotate(int[][] mat) {
        int n = mat.length, k = n - 1;
        for (int i = 0; i < n >> 1; i++)
            for (int j = i; j < k - i; j++) {
                int t = mat[i][j];
                mat[i][j] = mat[k - j][i];
                mat[k - j][i] = mat[k - i][k - j];
                mat[k - i][k - j] = mat[j][k - i];
                mat[j][k - i] = t;
            }
    }
}

// Problem: Rotate Image
// Problem Link: https://leetcode.com/problems/rotate-image/
// Approach: Rotate the matrix in-place layer by layer. For each group of four corresponding positions, perform a clockwise 4-way swap using a temporary variable.
// Time Complexity: O(n²) — every matrix element is processed once.
// Space Complexity: O(1) — in-place rotation.
