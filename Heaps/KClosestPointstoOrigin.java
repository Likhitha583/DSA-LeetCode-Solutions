class Pair {
    int[] p;
    int d;
    Pair(int p[]) {
        this.p = p;
        this.d = p[0] * p[0] + p[1] * p[1];
    }
}

class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int r[][] = new int[k][2];
        PriorityQueue<Pair> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(b.d, a.d));
        for (int[] a : points) {
            Pair p = new Pair(a);
            if (pq.size() < k)
                pq.offer(p);
            else if (p.d < pq.peek().d){
                pq.poll();
                pq.offer(p);
            }
        }
        int i = 0;
        while (!pq.isEmpty())
            r[i++] = pq.poll().p;
        return r;
    }
}

// Problem: K Closest Points to Origin
// Problem Link: https://leetcode.com/problems/k-closest-points-to-origin/
// Approach: Use a max-heap (PriorityQueue) of size k, ordered by squared Euclidean distance. Insert the first k points. For every remaining point, compare its distance with the heap's maximum distance. If it is smaller, remove the farthest point and insert the current point. Finally, extract the k closest points.
// Time Complexity: O(n log k), where n is the number of points.
// Space Complexity: O(k) — PriorityQueue, excluding the result array.
