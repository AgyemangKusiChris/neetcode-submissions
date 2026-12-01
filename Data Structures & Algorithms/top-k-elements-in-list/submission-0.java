class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> count = new HashMap<>();
        for (int n : nums) {
            count.put(n, count.getOrDefault(n, 0) + 1);
        }

        List<Integer>[] buckets = new List[nums.length + 1];
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ArrayList<>();
        }

        for (int n : count.keySet()) {
            int freq = count.get(n);
            buckets[freq].add(n);
        }

        int[] result = new int[k];
        int index = 0;

        for (int i = buckets.length - 1; i > 0 && index < k; i--) {
            for (int n : buckets[i]) {
                result[index] = n;
                index++;
                if (index == k) {
                    return result;
                }
            }
        }

        return result;
    }
}
