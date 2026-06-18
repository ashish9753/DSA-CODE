class Solution {
    public int[][] merge(int[][] intervals) {
        if(intervals.length <= 0) return intervals;

        Arrays.sort(intervals, (a,b) -> a[0] - b[0]);
        List<int[]> result = new ArrayList<>();
        int[] lastArr = intervals[0];
        result.add(lastArr);

        for(int[] inter: intervals){
            if(inter[0] <= lastArr[1]){
                lastArr[1] = Math.max(inter[1], lastArr[1]);
            }
            else{
                result.add(inter);
                lastArr = inter;
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}