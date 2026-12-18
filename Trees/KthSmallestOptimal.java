class Solution {
    int res = 0, cnt = 0;
    void inorder(TreeNode root) {
        if (root == null || cnt == 0)
            return;
        inorder(root.left);
        cnt--;
        if (cnt == 0) {
            res = root.val;
            return;
        }
        inorder(root.right);
    }
    public int kthSmallest(TreeNode root, int k) {
        cnt = k;
        inorder(root);
        return res;
    }
}

// Problem: Kth Smallest Element in a BST
// Problem Link: https://leetcode.com/problems/kth-smallest-element-in-a-bst/
// Approach: Use inorder DFS traversal (Left → Root → Right) of the BST, which visits nodes in ascending order. Decrement cnt at each visited node. When cnt becomes zero, store the current node's value and stop further traversal.
// Time Complexity: O(h + k), where h is the tree height. Worst case O(n).
// Space Complexity: O(h) — recursion stack.
