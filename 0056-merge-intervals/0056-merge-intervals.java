class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b)->{
            return Integer.compare(a[0], b[0]);
        });

        List<int[]> result = new ArrayList<>();

        int[] lastarr = intervals[0];
        result.add(intervals[0]);

        for(int[] inter: intervals){
            if(inter[0] <= lastarr[1]){
                lastarr[1] = Math.max(inter[1], lastarr[1]);
            }
            else{
                lastarr = inter;
                result.add(inter);
            }
        }

        return result.toArray(new int[result.size()][]);        
    }
}