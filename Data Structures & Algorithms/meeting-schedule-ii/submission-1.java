/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        int length = intervals.size();
        int[] start = new int[length];
        int[] end = new int[length];

        for(int i=0; i<length; i++){
            start[i] = intervals.get(i).start;
            end[i] = intervals.get(i).end;
        }
        Arrays.sort(start);
        Arrays.sort(end);
        int count = 0;
        int max = 0;
        int i =0;
        int j = 0;
        while(i<length){
            if(start[i] < end[j]){
                count++;
                i++;
            } else{
                count -- ;
                j++;
            }
            max = Math.max(max, count);
        }
        return max;
    }
}
