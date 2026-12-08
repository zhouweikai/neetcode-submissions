class Solution {

    public String encode(List<String> strs) {
        StringBuilder builder = new StringBuilder();
        for (String str : strs) {
            builder.append(str.length());
            builder.append('#');
            builder.append(str);
        }
        return builder.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int num = 0;
            while (str.charAt(i) != '#') {
                // go right till first "#" then come up with number, break
                num = num * 10 + Integer.valueOf(str.charAt(i) - '0');
                i++;
            }
            i++;
            StringBuilder builder = new StringBuilder();
            while (num > 0) {
                builder.append(str.charAt(i));
                i++;
                num--;
            }
            result.add(builder.toString());
        }
        return result;
    }
}
