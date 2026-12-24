class TimeMap {
    private HashMap<String, String> hm;
    public TimeMap() {
        hm = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        hm.put(key + timestamp, value);
    }

    public String get(String key, int timestamp) {
        while (timestamp >= 0) {
            String search = key + timestamp;

            if (hm.containsKey(search)) {
                return hm.get(search);
            }

            timestamp--;
        }

        return "";
    }
}

