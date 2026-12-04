class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, List<Integer>> numToIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            List<Integer> indexes = numToIndex.getOrDefault(num, new ArrayList<>());
            indexes.add(i);
            numToIndex.put(num, indexes);
        }
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int compensate = target - num;
            if (numToIndex.containsKey(compensate)) {
                if (num == compensate) {
                    if (numToIndex.get(num).size() >= 2) {
                        return new int[]{i, numToIndex.get(compensate).get(1)};
                    }
                    continue;
                }
                return new int[]{i, numToIndex.get(compensate).get(0)};
            }
        }
        return null;
    }
}
