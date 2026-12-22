class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize != 0){
            return false;
        }
        HashMap<Integer, Integer> fMap = new HashMap<>();
        for(int num : hand){
            fMap.put(num, fMap.getOrDefault(num, 0)+1);
        }
        Arrays.sort(hand);
        for(int num : hand){
            if(fMap.containsKey(num)){
                for(int i=1 ; i<=groupSize; i++){
                    if(fMap.containsKey(num)){
                        if(fMap.get(num) == 1){
                            fMap.remove(num);
                        } else {
                            fMap.put(num, fMap.get(num)-1);
                        }
                        num++;
                    } else{
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
