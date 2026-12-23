class Solution {
    public int characterReplacement(String s, int k) {
        int length = s.length();
        int res = k;
        int i = 0, j = 0;
        int[] count = new int[26];
        while (j < length) {
            count[s.charAt(j) - 'A']++;
            while (j - i + 1 - getMaxRepeating(count) > k) {
                count[s.charAt(i) - 'A']--;
                i++;
            }
            res = Math.max(res, j - i + 1);
            j++;
        }
        return res;
    }

    private int getMaxRepeating(int[] array) {
        int res = 0;
        for (int num : array)  {
            res = Math.max(res, num);
        }
        return res;
    }
}
