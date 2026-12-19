class Solution {
    public int maxArea(int[] heights) {
        int i = 0; int j = heights.length - 1;
        int res = (j - i) * Math.min(heights[i], heights[j]);
        while (i < j) {
            res = Math.max(res, (j - i) * Math.min(heights[i], heights[j]));
            if (heights[i] < heights[j]) {
                i++;
            } else {
                j--;
            }
        }
        return res;
    }
}
