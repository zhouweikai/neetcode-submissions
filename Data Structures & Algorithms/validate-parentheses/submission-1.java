class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        int i = 0;
        while (i < s.length()) {
            char cur = s.charAt(i);
            if (i == 0) {
                if (cur != '(' && cur != '{' && cur != '[') {
                    return false;
                } else {
                    stack.push(cur);
                    i++;
                    continue;
                }
            }
            if (cur == ')') {
                if (stack.isEmpty() || stack.pop() != '(') {
                    return false;
                }
                i++;
                continue;
            }
            if (cur == '}') {
                if (stack.isEmpty() || stack.pop() != '{') {
                    return false;
                }
                i++;
                continue;
            }
            if (cur == ']') {
                if (stack.isEmpty() || stack.pop() != '[') {
                    return false;
                }
                i++;
                continue;
            }
            stack.push(cur);
            i++;
        }
        return stack.isEmpty();
    }
}
