class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        int len = intervals.length;
        int[] start = new int[len];
        int[] end = new int[len];
        for(int i=0; i< len; i++){
            start[i] = intervals[i][0];
            end[i] = intervals[i][1];
        }
        List<int[]> merged = new ArrayList<>();
        merged.add(new int[]{start[0], end[0]});
        for(int i=1; i<len ; i++){
            if(start[i] <= merged.get(merged.size() - 1)[1]){
                merged.get(merged.size() - 1)[1] = Math.max(merged.get(merged.size() - 1)[1], end[i]);
                // merged.get(merged.size() - 1)[0] = Math.min(merged.get(merged.size() - 1)[0], start[i]);
            } else{
                merged.add(new int[]{start[i], end[i]});
            }
        }
        return merged.toArray(new int[merged.size()][]);
        
    }
}
