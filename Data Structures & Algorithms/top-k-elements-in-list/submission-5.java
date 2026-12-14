class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> fMap = new HashMap<>();
        for(int num : nums){
            fMap.put(num, fMap.getOrDefault(num, 0)+1);
        }   
        List<int[]> result = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entrySet : fMap.entrySet()){
            result.add(new int[]{entrySet.getKey(), entrySet.getValue()});
        }
        result.sort((a,b) -> b[1] - a[1]);
        int[] ans = new int[k];
        for(int i=0; i<k; i++){
            ans[i] = result.get(i)[0];
        }
        return ans;
    }
}
