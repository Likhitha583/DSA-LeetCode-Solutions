class Solution {
    public int kthSmallest(TreeNode root, int k) {
        ArrayList<Integer> res = new ArrayList<>();
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        while (!q.isEmpty()) {
            int s = q.size();
            for (int i = 0; i < s; i++) {
                TreeNode curr = q.poll();
                res.add(curr.val);
                if (curr.left != null)
                    q.add(curr.left);
                if (curr.right != null)
                    q.add(curr.right);
            }
        }
        Collections.sort(res);
        return res.get(k - 1);
    }
}

// Problem: Kth Smallest Element in a BST
// Problem Link: https://leetcode.com/problems/kth-smallest-element-in-a-bst/
// Approach: Use level-order traversal (BFS) to collect all node values into an ArrayList. Sort the list in ascending order and return the element at index k - 1.
// Time Complexity: O(n log n) — BFS takes O(n), and sorting takes O(n log n).
// Space Complexity: O(n) — ArrayList and BFS queue.
