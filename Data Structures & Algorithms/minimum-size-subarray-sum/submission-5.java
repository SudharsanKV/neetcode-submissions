class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int ans = Integer.MAX_VALUE;
        int j=0;
        int prefixSum = 0;
        for(int i=0; i< nums.length; i++){
            if(nums[i] == target){
                return 1;
            }
            prefixSum += nums[i];
            while(prefixSum >= target){
                ans = Math.min(ans, i-j+1);
                prefixSum -= nums[j];
                j++;
            }
        }
        return ans == Integer.MAX_VALUE ? 0 : ans;
    }
}