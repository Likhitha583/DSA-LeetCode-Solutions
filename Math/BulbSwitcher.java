class Solution {
    public int bulbSwitch(int n) {
        return (int)Math.sqrt(n);
    }
}

// Problem: Bulb Switcher
// Problem Link: https://leetcode.com/problems/bulb-switcher/
// Approach: Only bulbs at perfect-square positions remain ON after all rounds because perfect squares have an odd number of divisors. Therefore, the answer is the integer square root of n.
// Time Complexity: O(1)
// Space Complexity: O(1)
