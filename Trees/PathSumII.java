class Solution {
    List<List<Integer>> res;
    List<Integer> arr = new ArrayList<>();
    void pathsum(TreeNode root, int sum, int targetSum) {
        if (root == null)
            return;
        sum += root.val;
        arr.add(root.val);
        if (root.left == null && root.right == null) {
            if (sum == targetSum)
                res.add(new ArrayList(arr));
            arr.remove(arr.size() - 1);
            return;
        }
        pathsum(root.left, sum, targetSum);
        pathsum(root.right, sum, targetSum);
        arr.remove(arr.size() - 1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        if (root == null)
            return new ArrayList();
        res = new ArrayList<>();
        pathsum(root, 0, targetSum);
        arr.clear();
        return res;
    }
}

// Problem: Path Sum II
// Problem Link: https://leetcode.com/problems/path-sum-ii/
// Approach: Use DFS with backtracking to explore all root-to-leaf paths. Maintain the current path and its running sum. When a leaf is reached, if the sum equals targetSum, add a copy of the current path to the result. Backtrack by removing the last node before exploring another path.
// Time Complexity: O(n + L × h), where:n = number of nodes.L = number of valid paths.h = tree height.
// Space Complexity: O(h) auxiliary space (recursion stack and current path), excluding output.
