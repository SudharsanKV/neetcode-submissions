class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        // int i=0;
        int j=0;
        int sum = 0;
        int minLen = Integer.MAX_VALUE;
        for(int i=0; i< nums.length; i++){
            if(nums[i] == target){
                return 1;
            }
            sum += nums[i];
            while(sum >= target){
                minLen = Math.min(minLen, i-j+1);
                sum -= nums[j];
                j++;
            }
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}