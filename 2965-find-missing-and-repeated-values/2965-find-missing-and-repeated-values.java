class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[] arr = new int[n*m];

        int[] result = new int[2];

        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                int val = grid[i][j];
                arr[val-1]++;
            }
        }

        for(int i = 0; i<arr.length; i++){
            if(arr[i] >= 2){
                result[0] = i+1;
            }
            else if(arr[i] == 0){
                result[1] = i+1;
            }
        }

        return result;
    }
}