class Solution {
    public long extremumRatioSum(int[] nums) {
        long res = 0, k = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1])
                k++;
            else {
                res += (1L * k * (k + 1)) / 2;
                k = 1;
            }
        }
        res += (1L * k * (k + 1)) / 2;
        return res;
    }
}

// Problem: Sum of Subarray Extremum Ratios III
// Problem Link: https://leetcode.com/problems/sum-of-subarray-extremum-ratios-iii/
// Approach: Count consecutive groups of equal elements. For each group of length k, add the number of subarrays within that group using the formula k × (k + 1) / 2. Sum the contributions of all groups.
// Time Complexity: O(n)
// Space Complexity: O(1)
