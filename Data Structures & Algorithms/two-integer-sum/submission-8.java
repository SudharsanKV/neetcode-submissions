class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> numsMap = new HashMap<>();
        numsMap.put(nums[0], 0);
        int[] ans = new int[2];
        for(int i=1; i < nums.length; i++){
            int res = target - nums[i];
            if(numsMap.get(res) != null){
                ans[0] = numsMap.get(res);
                ans[1] = i;
                return ans;
            }
            numsMap.put(nums[i], i);
        }
        return ans;
        
    }
}
