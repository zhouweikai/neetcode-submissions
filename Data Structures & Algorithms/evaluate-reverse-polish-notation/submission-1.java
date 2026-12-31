class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        // Set<String> set = new HashSet<>();
        // set.add("+");
        // set.add("-");
        // set.add("*");
        // set.add("/");
        Set<String> set = Set.of("+", "-", "*", "/");
        for (String token : tokens) {
            if (!set.contains(token)) {
                stack.push(Integer.valueOf(token));
                continue;
            }
            int num1 = stack.pop();
            int num2 = stack.pop();
            if (token.equals("+")) {
                stack.push(num2 + num1);
            } else if (token.equals("-")) {
                stack.push(num2 - num1);
            } else if (token.equals("*")) {
                stack.push(num2 * num1);
            } else {
                stack.push(num2 / num1);
            }
        }
        return stack.pop();
    }
}
