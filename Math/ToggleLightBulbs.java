class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set = new HashSet<>();
        for (int bulb : bulbs) {
            if (!set.add(bulb)) {
                set.remove(bulb);
            }
        }
        List<Integer> res = new ArrayList<>(set);
        Collections.sort(res);
        return res;
    }
}

// Problem: Toggle Light Bulbs
// Problem Link: https://leetcode.com/problems/toggle-light-bulbs/
// Approach: Use a HashSet to track bulbs that are currently ON. If a bulb is already present, remove it (toggle OFF); otherwise, add it (toggle ON). Finally, convert the set into a list and sort it in ascending order.
// Time Complexity: O(n + k log k), where n is the input size and k is the number of bulbs remaining ON.
// Space Complexity: O(k) — HashSet and result list.
