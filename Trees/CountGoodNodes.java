class Solution {
    int cnt = 0;
    void backtrack(TreeNode root, int prev) {
        if (root == null)
            return;
        if (root.val >= prev)
            cnt++;
        int max = Math.max(prev, root.val);
        backtrack(root.left, max);
        backtrack(root.right, max);
        return;
    }
    public int goodNodes(TreeNode root) {
        cnt = 0;
        backtrack(root, Integer.MIN_VALUE);
        return cnt;
    }
}

// Problem: Count Good Nodes in Binary Tree
// Problem Link: https://leetcode.com/problems/count-good-nodes-in-binary-tree/
// Approach: Use DFS traversal while maintaining the maximum value encountered along the path from the root to the current node. If the current node's value is greater than or equal to this maximum, count it as a good node. Update the maximum before exploring the left and right subtrees.
// Time Complexity: O(n), where n is the number of nodes.
// Space Complexity: O(h), where h is the height of the tree (recursion stack).
