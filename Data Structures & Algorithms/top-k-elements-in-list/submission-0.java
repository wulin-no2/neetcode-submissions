class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // priority queue
        // map
        Map<Integer, Integer> map = new HashMap<>();
        PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>((b,a) -> a.getValue() - b.getValue()); // maxHeap
        for(int num: nums){
            if(map.containsKey(num)){
                map.put(num, map.get(num) + 1);
            } else{
                map.put(num, 1);
            }
        }
        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            pq.offer(entry);
        }
        int[] res = new int[k];
        while(k > 0){
            res[k - 1] =pq.poll().getKey();
            k--;
        }
        return res;
        
    }
}
