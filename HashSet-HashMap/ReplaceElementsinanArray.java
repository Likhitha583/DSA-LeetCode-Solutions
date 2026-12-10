class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++)
            map.put(nums[i], i);
        for (int i = 0; i < operations.length; i++) {
            int k = map.get(operations[i][0]);
            nums[k] = operations[i][1];
            map.remove(operations[i][0]);
            map.put(operations[i][1], k);
        }
        return nums;
    }
}

// Problem: Replace Elements in an Array
// Problem Link: https://leetcode.com/problems/replace-elements-in-an-array/
// Approach: Use a HashMap to store each number and its index in the array. For every operation, retrieve the index of the old value, replace it with the new value, remove the old mapping, and update the map with the new value and its index.
// Time Complexity: O(n + m), where n is the array length and m is the number of operations (average case).
// Space Complexity: O(n) (HashMap).
