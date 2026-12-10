class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] fromLeft = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if (i == 0) {
                fromLeft[0] = 1;
                continue;
            }
            fromLeft[i] = fromLeft[i - 1] * nums[i - 1];
        }
        int[] fromRight = new int[nums.length];
        for (int i = nums.length - 1; i >= 0; i--) {
            if (i == nums.length - 1) {
                fromRight[i] = 1;
                continue;
            }
            fromRight[i] = fromRight[i + 1] * nums[i + 1];
        }
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            result[i] = fromLeft[i] * fromRight[i];
        }
        return result;
    }
}  


/**
1 2 4 6
1 1 2 8
48 24 6 1
**/