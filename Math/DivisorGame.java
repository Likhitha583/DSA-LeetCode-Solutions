class Solution {
    public boolean divisorGame(int n) {
        if (n % 2 == 0)
            return true;
        return false;
    }
}

// Problem: Divisor Game
// Problem Link: https://leetcode.com/problems/divisor-game/
// Approach: Use the mathematical observation that Alice wins if and only if n is even. If n is even, Alice can choose an odd divisor and leave Bob with an odd number. If n is odd, every divisor is odd, so Alice leaves Bob with an even number and eventually loses.
// Time Complexity: O(1)
// Space Complexity: O(1)
