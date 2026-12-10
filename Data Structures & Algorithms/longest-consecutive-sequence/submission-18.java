class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> numSet = new HashSet<>();
        for(int num: nums){
            numSet.add(num);
        }
        int ans = 0;
        for(int num : numSet){
            int count = 0;
            if(!numSet.contains(num-1)){
                while(numSet.contains(num)){
                    count++;
                    num++;
                }
            }
            ans = Math.max(ans, count);
        }
        return ans;
    }
}
