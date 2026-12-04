class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set numSet = new HashSet();
        for (int num : nums) {
            if (!numSet.add(num)) {
                return true;
            }
        }
        return false;
    }
}