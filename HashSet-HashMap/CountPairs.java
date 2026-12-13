class Solution {
    public long countPairs(int[] nums, int d) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        long n = nums.length, cnt = 0;
        for (int i = 0; i < n; i++) {
            int k = nums[i], s = 0;
            while (k > 0) {
                s += (k % 10);
                k /= 10;
            }
            nums[i] = s;
        }
        for (int i = d; i < n; i++) {
            hm.put(nums[i - d], hm.getOrDefault(nums[i - d], 0) + 1);
            cnt += hm.getOrDefault(nums[i], 0);
        }
        return cnt;
    }
}

// Problem: Count Pairs With Equal Digit Sum and Index Gap
// Problem Link: https://leetcode.com/problems/count-pairs-with-equal-digit-sum-and-index-gap/
// Approach: First, replace each number with its digit sum. Then use a HashMap to maintain the frequencies of digit sums from indices that are exactly d positions behind the current index. For each element, add its matching frequency to the pair count.
// Time Complexity: O(n × log M), where M is the maximum number in the array.
// Space Complexity: O(n) (HashMap).
