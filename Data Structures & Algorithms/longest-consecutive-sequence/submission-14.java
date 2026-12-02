class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        if(nums.length <= 0){
            return 0;
        }
        int currLen = 1;
        int maxLen = 1;
        for(int i=1; i < nums.length; i++){
            if(nums[i] == nums[i-1]){
                continue;
            }
            if(nums[i] == nums[i-1]+1){
                currLen++;
            } else{
                currLen=1;
            }
            maxLen = Math.max(maxLen, currLen);
        }
        return maxLen;
        
    }
}
