class TimeMap {
    Map<String, List<Pair<Integer, String>>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        List<Pair<Integer, String>> list = map.getOrDefault(key, new ArrayList<>());
        list.add(new Pair<>(timestamp, value));
        map.put(key, list);
    }
    
    public String get(String key, int timestamp) {
        if (!map.containsKey(key)) {
            return "";
        }
        List<Pair<Integer, String>> list = map.get(key);
        int l = 0, r = list.size() - 1;
        while (l + 1 < r) {
            int m = l + (r - l) / 2;
            Pair<Integer, String> pair = list.get(m);
            if (pair.getKey() == timestamp) {
                return pair.getValue();
            } else if (pair.getKey() < timestamp) {
                l = m;
            } else {
                r = m - 1;
            }
        }
        if (list.get(r).getKey() <= timestamp) {
            return list.get(r).getValue();
        }
        if (list.get(l).getKey() <= timestamp) {
            return list.get(l).getValue();
        }
        return "";
    }
}
