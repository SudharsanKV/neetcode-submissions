class Solution {
    public int[] productExceptSelf(int[] nums) {
        int len = nums.length;
        int[] presum = new int[len];
        presum[0] = nums[0];
        for(int i=1; i<len; i++){
            presum[i] = presum[i-1]* nums[i];
        }

        int[] postsum = new int[len];
        postsum[len-1] = nums[len-1];
        for(int i=len-2; i>=0; i--){
            postsum[i] = postsum[i+1]* nums[i];
        }

        int[] result = new int[len];
        for(int i=0; i< nums.length; i++){
            if(i==0){
                result[i] = postsum[i+1];
            } else if(i==len-1){
                result[i] = presum[i-1];
            } else{
                result[i] = presum[i-1] * postsum[i+1];
            }
        }
        return result;
    }
}  
