class Solution {
    public int minLights(int[] lights) {
        int n = lights.length, l = 0, len = 0, res = 0;
        int[] d = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                d[Math.max(0, i - v)] += 1;
                d[Math.min(n, i + v + 1)] -= 1;
            }
        }
        d[n] += 1;
        for (int i = 0; i <= n; i++) {
            l += d[i];
            if (l > 0) {
                res += (len + 2) / 3;
                len = 0;
            } else
                len++;
        }
        return res;
    }
}

// Problem: Minimum Lights to Illuminate a Road
// Problem Link: https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/
// Approach: Use a difference array (range marking) to identify which positions are already covered by existing lights. For each light, mark its coverage interval using increment and decrement operations. Then traverse the difference array using a running coverage count. For every uncovered segment, calculate the required number of additional lights using (len + 2) / 3.
// Time Complexity: O(n)
// Space Complexity: O(n) — difference array.
