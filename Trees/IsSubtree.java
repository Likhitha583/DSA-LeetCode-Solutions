public class Solution {
    boolean isSame(TreeNode s, TreeNode t) {
        if (s == null && t == null)
            return true;
        if (s == null || t == null)
            return false;
        if (s.val != t.val)
            return false;
        return isSame(s.left, t.left) && isSame(s.right, t.right);
    }

    public boolean isSubtree(TreeNode s, TreeNode t) {
        if (s == null)
            return false;
        if (isSame(s, t))
            return true;
        return isSubtree(s.left, t) || isSubtree(s.right, t);
    }
}

// Problem: Subtree of Another Tree
// Problem Link: https://leetcode.com/problems/subtree-of-another-tree/
// Approach: Traverse the main tree recursively. At each node, use isSame() to check whether the subtree rooted at that node is identical to the given tree t. If not, recursively search the left and right subtrees.
// Time Complexity: O(n × m), where n is the number of nodes in tree s and m is the number of nodes in tree t.
// Space Complexity: O(h₁ + h₂), where h₁ and h₂ are the heights of the two trees (recursion stack).
