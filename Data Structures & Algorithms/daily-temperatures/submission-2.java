class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> stack = new ArrayDeque<>();
        int[] res = new int[temperatures.length];
        int i = 0;
        while (i < temperatures.length) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int oldIndex = stack.pop();
                res[oldIndex] = i - oldIndex;
            }
            stack.push(i);
            i++;
        }
        return res;
    }
}
