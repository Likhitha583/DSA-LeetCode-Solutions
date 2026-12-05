class Solution {
    public String resultingString(String s) {
        Stack<Character> stk = new Stack<>();
        StringBuilder sb = new StringBuilder();
        char ch1 = s.charAt(0);
        stk.push(s.charAt(0));
        for (int i = 1; i < s.length(); i++) {
            if (!stk.isEmpty())
                ch1 = stk.peek();
            char ch2 = s.charAt(i);
            int d = Math.abs(ch1 - ch2);
            if (!stk.isEmpty() && (d == 1 || d == 25))
                stk.pop();
            else
                stk.push(ch2);
        }
        while (!stk.isEmpty())
            sb.append(stk.pop());
        return sb.reverse().toString();
    }
}

// Problem: Resulting String After Adjacent Removals
// Problem Link: https://leetcode.com/problems/resulting-string-after-adjacent-removals/
// Approach: Use a stack to process characters. For each character, compare it with the stack's top element. If their alphabetical distance is 1 or 25 (adjacent characters, including circular adjacency between a and z), pop the top element. Otherwise, push the current character. Finally, reverse the stack contents to obtain the resulting string.
// Time Complexity: O(n)
// Space Complexity: O(n) (stack and StringBuilder).
