class Solution {
    public int[][] insert(int[][] intervalss, int[] newInterval) {
        
        int n = intervalss.length;

        int[][] intervals = Arrays.copyOf(intervalss, n+1);
        intervals[n] = newInterval; 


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