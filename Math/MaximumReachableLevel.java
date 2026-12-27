class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        if (x < 70) {
            int k = Math.min(70 - x, t / fastRate);
            x += k;
            t -= k * fastRate;
        }
        if (x >= 70 && t > 0) {
            int k = Math.min(100 - x, t / slowRate);
            x += k;
            t -= k * slowRate;
        }
        return x;
    }
}

// Problem: Maximum Reachable Level
// Problem Link: https://leetcode.com/problems/maximum-reachable-level/
// Approach: Use a greedy approach. First, spend the available time increasing x up to 70 using the faster rate. If time remains, use the slower rate to increase x up to 100. Return the final level.
// Time Complexity: O(1)
// Space Complexity: O(1)
