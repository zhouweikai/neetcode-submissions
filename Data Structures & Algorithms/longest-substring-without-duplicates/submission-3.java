class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s.length() == 0) {
            return 0;
        }
        int[] dup = new int[128];
        int i = 0;
        int j = 0;
        int res = 0;
        while (i <= j) {
            while (j < s.length() && dup[s.charAt(j)] == 0) {
                dup[s.charAt(j)] = 1;
                j++;
            }
            res = Math.max(res, j - i);
            if (j == s.length()) {
                break;
            }
            while (dup[s.charAt(j)] == 1) {
                dup[s.charAt(i)] = 0;
                i++;
            }
        }
        return res;
    }
}
