class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            int value = map.getOrDefault(c, 0);
            if (value == 0) {
                return false;
            } else if (value == 1) {
                map.remove(c);
            } else {
                map.put(c, value - 1);
            }
        }
        return map.isEmpty();
    }
}
