class Solution {
    int bs(int[] potions, int s, long success) {
        int low = 0, n = potions.length, high = n - 1, mid;
        while (low <= high) {
            mid = low + (high - low) / 2;
            if (potions[mid] >= (success + s - 1) / s) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return n - low;
    }

    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int n = spells.length;
        int[] res = new int[n];
        Arrays.sort(potions);
        for (int i = 0; i < n; i++) {
            res[i] = bs(potions, spells[i], success);
        }
        return res;
    }
}

// Problem: Successful Pairs of Spells and Potions
// Problem Link: https://leetcode.com/problems/successful-pairs-of-spells-and-potions/
// Approach: Sort the potions array. For each spell, use binary search to find the first potion that satisfies the required success condition. The number of successful pairs is the number of elements from that position to the end of the array.
// Time Complexity: O(m log m + n log m), where n is the number of spells and m is the number of potions.
// Space Complexity: O(1) auxiliary space, excluding the result array and sorting implementation.
