

class TimeMap {
    private static class Entry {
        int time;
        String value;

        Entry(int time, String value) {
            this.time = time;
            this.value = value;
        }
    }

    private HashMap<String, List<Entry>> map;

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        if (!map.containsKey(key)) {
            map.put(key, new ArrayList<>());
        }
        map.get(key).add(new Entry(timestamp, value));
    }

    public String get(String key, int timestamp) {
        if (!map.containsKey(key)) {
            return "";
        }

        List<Entry> list = map.get(key);
        int l = 0;
        int r = list.size() - 1;
        String result = "";

        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (list.get(mid).time <= timestamp) {
                result = list.get(mid).value;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        return result;
    }
}