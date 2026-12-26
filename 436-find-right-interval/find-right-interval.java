class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int [] result = new int[intervals.length];
        for(int i = 0; i<intervals.length; i++){
            int minStartIdx = -1;

            for(int j = 0; j<intervals.length; j++){
                if(intervals[j][0] >= intervals[i][1]){
                    if(minStartIdx == -1){
                        minStartIdx = j;
                    }
                if(intervals[j][0] < intervals[minStartIdx][0]){
                    minStartIdx = j;
                }
            }
        }
            result[i] = minStartIdx;

        }
        return result;
    }
}
