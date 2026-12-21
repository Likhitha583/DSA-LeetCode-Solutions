class Solution {
    int ans = Integer.MIN_VALUE;
    int pathsum(TreeNode root) {
        if (root == null)
            return 0;
        int lt = Math.max(pathsum(root.left), 0);
        int rt = Math.max(pathsum(root.right), 0);
        ans = Math.max(ans, lt + rt + root.val);
        return root.val + Math.max(lt, rt);
    }
    public int maxPathSum(TreeNode root) {
        pathsum(root);
        return ans;
    }
}

// Problem: Binary Tree Maximum Path Sum
// Problem Link: https://leetcode.com/problems/binary-tree-maximum-path-sum/
// Approach: Use postorder DFS. For each node, calculate the maximum gain from its left and right subtrees, ignoring negative gains using Math.max(gain, 0). Update the global maximum path sum using both gains and the current node's value. Return the maximum one-sided gain to the parent.
// Time Complexity: O(n) — each node is visited once.
// Space Complexity: O(h) — recursion stack, where h is the tree height.
