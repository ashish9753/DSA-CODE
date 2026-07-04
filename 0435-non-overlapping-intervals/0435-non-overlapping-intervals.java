class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        int[] lastArray = intervals[0];
        int count = 0;
        for (int i = 1; i < intervals.length; i++) {
            int[] inter = intervals[i];
            if(inter[0] < lastArray[1]){
                count++;
                lastArray[1] = Math.min(lastArray[1], inter[1]);
            }
            else{
                lastArray = inter;
            }
        }
        return count;
    }
}