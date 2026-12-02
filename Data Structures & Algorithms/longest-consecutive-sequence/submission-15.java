class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> numSet = new HashSet<>();
        for(int n: nums){
            numSet.add(n);
        }
        int maxLen = 0;
        for(int num : numSet){
            if(!numSet.contains(num-1)){
                int currNum = num;
                int currLen = 1;
                while(numSet.contains(currNum+1)){
                    currNum++;
                    currLen++;
                }
                maxLen = Math.max(maxLen, currLen);
            }
        }
        return maxLen;
        
    }
}
