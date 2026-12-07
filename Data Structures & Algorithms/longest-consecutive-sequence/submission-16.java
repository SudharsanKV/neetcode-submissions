class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> numSet = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            numSet.add(nums[i]);
        }
        int ans = 0;
        for(int num: nums){
            if(!numSet.contains(num-1)){
                int count = 0;
                while(numSet.contains(num)){
                    count++;
                    num+=1;
                }
                ans = Math.max(ans, count);
            }
        }
        return ans;
        
    }
}
