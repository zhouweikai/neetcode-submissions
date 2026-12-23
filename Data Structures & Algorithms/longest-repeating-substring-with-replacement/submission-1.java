class Solution {
    public int characterReplacement(String s, int k) {
        int res = k;
        int i = 0, j = 0;
        int[] count = new int[26];
        int maxFreq = 0;
        while (j < s.length()) {
            count[s.charAt(j) - 'A']++;
            maxFreq = Math.max(maxFreq, count[s.charAt(j) - 'A']);
            while (j - i + 1 - maxFreq > k) {
                count[s.charAt(i) - 'A']--;
                i++;
            }
            res = Math.max(res, j - i + 1);
            j++;
        }
        return res;
    }
}
