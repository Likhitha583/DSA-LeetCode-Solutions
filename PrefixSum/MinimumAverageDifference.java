class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length, mi = 0;
        long mindiff = Long.MAX_VALUE, l = 0, diff, sum = 0, ls = 0;
        for (int i = 0; i < n; i++)
            sum += nums[i];
        for (int i = 0; i < n; i++) {
            ls += nums[i];
            if (i != n - 1)
                l = ((sum - ls) / (n - i - 1));
            else
                l = 0;
            diff = Math.abs((ls / (i + 1)) - l);
            if (diff < mindiff) {
                mindiff = diff;
                mi = i;
            }
        }
        return mi;
    }
}

// Problem: Minimum Average Difference
// Problem Link: https://leetcode.com/problems/minimum-average-difference/
// Approach: Use prefix sums to calculate the average of the left and right portions for every index. Maintain the total sum and left prefix sum to calculate averages efficiently. Track the index with the minimum absolute difference. For the last index, consider the right average as 0.
// Time Complexity: O(n)
// Space Complexity: O(1)
