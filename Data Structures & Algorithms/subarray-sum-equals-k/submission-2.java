class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> numMap = new HashMap<>();
        numMap.put(0,1);
        int prefixSum = 0;
        int count = 0;
        for(int num: nums){
            prefixSum += num;
            int required = prefixSum - k;
            count += numMap.getOrDefault(required, 0);
            numMap.put(prefixSum, numMap.getOrDefault(prefixSum,0)+1);
        }
        return count;
    }
}