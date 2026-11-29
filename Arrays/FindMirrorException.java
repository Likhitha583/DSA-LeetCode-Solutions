class Solution {
    int reverse(int n) {
        int res = 0;
        while (n > 0) {
            res = res * 10 + n % 10;
            n /= 10;
        }
        return res;
    }

    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        for (int i = 0; i < nums.length; i++) {
            int v = reverse(nums[i]);
            if (!set.contains(v))
                return nums[i];
        }
        return -1;
    }
}

// Problem: Find the Mirror Exception
// Problem Link: https://leetcode.com/problems/find-the-mirror-exception/
// Approach: Store all array elements in a HashSet. Traverse the array, reverse each number, and check whether its reversed value exists in the set. Return the first number whose reverse is absent; otherwise, return -1.
// Time Complexity: O(n × d), where d is the maximum number of digits in an element.
// Space Complexity: O(n) (HashSet).
