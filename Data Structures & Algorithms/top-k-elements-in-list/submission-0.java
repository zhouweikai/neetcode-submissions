class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            int value = freq.getOrDefault(num, 0);
            freq.put(num, value + 1);
        }
        // Implement comparator so it compares the second Integer
        PriorityQueue<Map.Entry<Integer, Integer>> queue =
    new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));
        int i = 0;
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            if (i < k) {
                queue.offer(entry);
            } else {
                queue.offer(entry);
                queue.poll();
            }
            i++;
        }
        List<Integer> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            result.add(queue.poll().getKey());
        }
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
