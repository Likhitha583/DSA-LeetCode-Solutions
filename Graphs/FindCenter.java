class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        if (edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1])
            return edges[0][0];
        else if (edges[0][1] == edges[1][0] || edges[0][1] == edges[1][1])
            return edges[0][1];
        return 0;
    }
}

// Problem: Find Center of Star Graph
// Problem Link: https://leetcode.com/problems/find-center-of-star-graph/
// Approach: Compare the endpoints of the first two edges. Since every edge in a star graph contains the center node, the common vertex between these two edges is the center.
// Time Complexity: O(1)
// Space Complexity: O(1)
