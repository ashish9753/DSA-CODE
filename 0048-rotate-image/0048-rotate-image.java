class Solution {
    public void reverse(int[][] matrix, int r){
        int lo = 0;
        int hi = matrix[0].length - 1;
        while(lo < hi){
            int temp = matrix[r][lo];
            matrix[r][lo] = matrix[r][hi];
            matrix[r][hi] = temp;
            lo++;
            hi--;
        }
    }
    public void rotate(int[][] matrix) {
        int r = matrix.length;
        int c = matrix.length;

        for(int i = 0; i < r-1; i++){
            for(int j = i+1; j<c; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for(int i = 0; i < r; i++){
            reverse(matrix, i);
        }
    }
}