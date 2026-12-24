class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];
        for (char c : s1.toCharArray()) {
            freq1[c - 'a']++;
        }
        for (int k = 0; k < s1.length(); k++) {
            freq2[s2.charAt(k) - 'a']++;
        }
        int i = 0, j = s1.length() - 1;
        while (j < s2.length()) {
            if (i != 0) {
                freq2[s2.charAt(i - 1) - 'a']--;
                freq2[s2.charAt(j) - 'a']++;
            }
            if (Arrays.equals(freq1, freq2)) {
                return true;
            }
            i++;
            j++;
        }
        return false;
    }
}
