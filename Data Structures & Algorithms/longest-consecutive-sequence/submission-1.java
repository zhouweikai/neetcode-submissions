class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int best = 0;
        for (int value : set) {
            if (set.contains(value - 1)) continue;
            int length = 1;
            while (set.contains(value + length)) {
                length++;
            }
            best = Math.max(best, length);
        }
        return best;
    }
}
