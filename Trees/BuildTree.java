class Solution {
    int idx = 0;
    HashMap<Integer, Integer> hm = new HashMap<>();
    TreeNode build(int l, int r, int[] pre) {
        if (l > r)
            return null;
        int k = hm.get(pre[idx]);
        TreeNode root = new TreeNode(pre[idx++]);
        root.left = build(l, k - 1, pre);
        root.right = build(k + 1, r, pre);
        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        hm.clear();
        idx = 0;
        for (int i = 0; i < inorder.length; i++)
            hm.put(inorder[i], i);
        TreeNode root = build(0, inorder.length - 1, preorder);
        return root;
    }
}

// Problem: Construct Binary Tree from Preorder and Inorder Traversal
// Problem Link: https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/
// Approach: Use recursive tree construction with preorder and inorder traversals. Preorder identifies the root node, while the HashMap finds its position in inorder. Elements to the left form the left subtree, and elements to the right form the right subtree. Recursively repeat this process.
// Time Complexity: O(n) — each node is created once, and HashMap lookups take O(1) average time.
// Space Complexity: O(n) — HashMap storage and recursion stack (worst case).
