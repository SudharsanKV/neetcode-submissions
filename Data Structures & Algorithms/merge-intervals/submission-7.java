class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();
        merged.add(intervals[0]);
        for(int i=1; i<intervals.length; i++){
            int[] interval = intervals[i];
            int[] lastPair = merged.remove(merged.size()-1);
            if(interval[0] <= lastPair[1]){
                int start = Math.min(lastPair[0], interval[0]);
                int end = Math.max(lastPair[1], interval[1]);
                merged.add(new int[]{start, end});
            } else{
                merged.add(lastPair);
                merged.add(new int[]{interval[0], interval[1]});
            }
        }
        return merged.toArray(new int[merged.size()][]);
        
    }
}
