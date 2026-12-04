class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<Integer>> map = new HashMap<>();
        for (int j = 0; j < strs.length; j++) {
            int[] array = new int[26];
            String str = strs[j];
            for (int i = 0; i < str.length(); i++) {
                char c = str.charAt(i);
                array[c - 'a']++;
            }
            String arrayString = Arrays.toString(array);
            List existingList = map.getOrDefault(arrayString, new ArrayList<>());
            existingList.add(j);
            map.put(arrayString, existingList);
        }
        List<List<String>> result = new ArrayList<>();
        for (String entry : map.keySet()) {
            result.add(map.get(entry).stream().map(i -> strs[i]).toList());
        }
        return result;
    }
}
