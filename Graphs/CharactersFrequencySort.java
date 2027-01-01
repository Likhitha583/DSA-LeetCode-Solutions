class Pair {
    Character c;
    int f;
    Pair(Character c, int f) {
        this.c = c;
        this.f = f;
    }
}

class Solution {
    public String frequencySort(String s) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> b.f - a.f);
        StringBuilder sb = new StringBuilder();
        HashMap<Character, Integer> hm = new HashMap<>();
        for (int i = 0; i < s.length(); i++)
            hm.put(s.charAt(i), hm.getOrDefault(s.charAt(i), 0) + 1);
        for (Character c : hm.keySet())
            pq.offer(new Pair(c, hm.get(c)));
        while (!pq.isEmpty()) {
            Pair p = pq.poll();
            int t = p.f;
            while (t-- > 0)
                sb.append(p.c);
        }
        return sb.toString();
    }
}

// Problem: Sort Characters By Frequency
// Problem Link: https://leetcode.com/problems/sort-characters-by-frequency/
// Approach: Use a HashMap to count the frequency of each character. Insert each character and its frequency into a max-heap (PriorityQueue) ordered by descending frequency. Repeatedly remove the most frequent character and append it to the StringBuilder according to its frequency.
// Time Complexity: O(n + m log m), where n is the string length and m is the number of distinct characters.
// Space Complexity: O(m + n) — HashMap, PriorityQueue, and StringBuilder.
