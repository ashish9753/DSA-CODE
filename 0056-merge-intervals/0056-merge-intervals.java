class Solution {
    public int[][] merge(int[][] intervals) {
        int r = intervals.length;
        int[][] arr = new int[r][2];
        for(int i =0; i<r; i++){
            arr[i][0] = intervals[i][0];
            arr[i][1] = intervals[i][1];
        }
        Arrays.sort(arr, (a, b)->Integer.compare(a[0], b[0]));
        List<int[]> result = new ArrayList<>();
        int[] last = arr[0];
        result.add(last);

        for(int[] inter: arr){
            if(inter[0] <= last[1]){
                last[1] = Integer.max(inter[1], last[1]);
            }
            else{
                result.add(inter);
                last = inter;
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}