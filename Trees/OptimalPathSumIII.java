class Solution {
    int res = 0;
    void dfs(TreeNode root, long sum, int targetSum, HashMap<Long, Integer> map) {
        if (root == null)
            return;
        sum += root.val;
        res += map.getOrDefault(sum - targetSum, 0);
        map.put(sum, map.getOrDefault(sum, 0) + 1);
        dfs(root.left, sum, targetSum, map);
        dfs(root.right, sum, targetSum, map);
        map.put(sum, map.get(sum) - 1);
        if (map.get(sum) == 0)
            map.remove(sum);
    }
    public int pathSum(TreeNode root, int targetSum) {
        res = 0;
        HashMap<Long, Integer> map = new HashMap<>();
        map.put(0L, 1);
        dfs(root, 0L, targetSum, map);
        return res;
    }
}

// Problem: Path Sum III
// Problem Link: https://leetcode.com/problems/path-sum-iii/
// Approach: Use DFS with Prefix Sum + HashMap.Maintain the running prefix sum from the root to the current node.Check how many previous prefix sums equal sum - targetSum. Add that frequency to res.Store the current prefix sum in the HashMap.After exploring both subtrees, decrement its frequency and remove it if the frequency becomes zero (backtracking).
// Time Complexity: O(n) average — each node is visited once, with O(1) average HashMap operations.
// Space Complexity: O(n) — HashMap and recursion stack in the wolrst case.
