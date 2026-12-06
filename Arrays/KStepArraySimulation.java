class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        while (k-- > 0) {
            int up[] = nums.clone();
            for (int i = 0; i < n; i++) {
                int c = 0;
                if (i > 0 && nums[i] > nums[i - 1])
                    up[i]++;
                if (i < n - 1 && nums[i] <= nums[i + 1])
                    up[i]--;
            }
            nums = up;
        }
        return nums;
    }
}

// Problem: K-Step Array Simulation
// Problem Link: https://leetcode.com/problems/k-step-array-simulation/
// Approach: Simulate the operation for k iterations. Clone the array in each iteration so that updates are based on the original values of the current iteration. Increment an element if it is greater than its left neighbor and decrement it if it is less than or equal to its right neighbor.
// Time Complexity: O(n × k)
// Space Complexity: O(n) (for the cloned array).
