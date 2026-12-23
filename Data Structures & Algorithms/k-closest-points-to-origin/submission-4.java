class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int length = points.length;
        double[][] distance = new double[length][2];
        for(int i=0; i<length; i++){
            double x = Math.pow(points[i][0], 2);
            double y = Math.pow(points[i][1], 2);
            double d = Math.sqrt(x+y);
            distance[i][0] = i;
            distance[i][1] = d;
        }
        Arrays.sort(distance, (a,b) ->Double.compare(a[1], b[1]));
        int[][] result = new int[k][2];
        for(int i=0; i<k; i++){
            result[i][0] = points[(int) distance[i][0]][0];
            result[i][1] = points[(int) distance[i][0]][1];
        }
        return result;
    }
}