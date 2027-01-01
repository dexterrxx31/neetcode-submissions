class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();

        for(int n : nums){
            mp.put(n, mp.getOrDefault(n, 0)+1);
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>(Comparator.comparingInt(mp::get));

        for(int n : mp.keySet()){
            minHeap.offer(n);
            if(minHeap.size() > k) minHeap.poll();
        }

        int[] result = new int[k];
        for(int i = 0; i < k; i++){
            result[i] = minHeap.poll();
        }

        return result;

    }
}
