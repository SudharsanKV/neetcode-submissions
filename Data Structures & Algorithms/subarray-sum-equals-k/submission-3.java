class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> fMap = new HashMap<>();
        fMap.put(0,1); // Here we store prefixSum in the Map
        int prefixSum = 0;
        int count = 0;
        for(int num : nums){
            prefixSum += num; 
            int target = prefixSum - k; // CurrentSum - target gives any previously seen prefixSum?
            count += fMap.getOrDefault(target, 0); // Here we are checking hwo many times we have seen that prefixSum before
            fMap.put(prefixSum, fMap.getOrDefault(prefixSum,0)+1);
        }
        return count;
    }
}