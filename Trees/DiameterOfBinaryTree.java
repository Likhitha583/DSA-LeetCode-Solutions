class Solution {
    int d = 0;
    public int diameter(TreeNode root) {
        if (root == null)
            return 0;
        int lht = diameter(root.left);
        int rht = diameter(root.right);
        d = Math.max(lht + rht, d);
        return 1 + Math.max(lht, rht);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        diameter(root);
        return d;
    }
}

// Problem: Diameter of Binary Tree
// Problem Link: https://leetcode.com/problems/diameter-of-binary-tree/
// Approach: Use postorder DFS to calculate the height of each subtree. At every node, calculate the diameter passing through it as left height + right height and update the maximum diameter. Return the height to the parent.
// Time Complexity: O(n) — each node is visited once.
// Space Complexity: O(h) — recursion stack, where h is the tree height.
