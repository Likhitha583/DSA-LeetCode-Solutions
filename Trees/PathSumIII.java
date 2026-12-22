class Solution {
    int res = 0;
    void helper(TreeNode root, long sum, int targetSum) {
        if (root == null)
            return;
        sum += root.val;
        if (sum == targetSum)
            res += 1;
        helper(root.left, sum, targetSum);
        helper(root.right, sum, targetSum);
    }
    public void dfs(TreeNode root, int targetSum) {
        if (root == null)
            return;
        helper(root, 0, targetSum);
        dfs(root.left, targetSum);
        dfs(root.right, targetSum);
    }
    public int pathSum(TreeNode root, int targetSum) {
        res = 0;
        if (root == null)
            return 0;
        dfs(root, targetSum);
        return res;
    }
}

// Problem: Path Sum III
// Problem Link: https://leetcode.com/problems/path-sum-iii/
// Approach: Use two recursive DFS functions:dfs() starts a new path from every node in the tree.helper() explores all downward paths starting from that node while maintaining the running sum.Whenever the running sum equals targetSum, increment the result count.
// Time Complexity: O(n²) worst case — for every node, you may traverse its entire subtree.
// Space Complexity: O(h) — recursion stack, where h is the tree height.
