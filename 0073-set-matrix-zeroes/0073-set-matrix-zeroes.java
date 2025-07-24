class Solution {
    static void setzero(int r, int c , int[][] mat){
        for(int i=0; i<mat.length; i++){
            if(mat[i][c] == 0) continue;
            else{
                mat[i][c] = -1001;
            }
        }
        for(int i=0; i<mat[0].length; i++){
            if(mat[r][i] == 0) continue;
            else{
                mat[r][i] = -1001;
            }
        }
    }
    public void setZeroes(int[][] matrix) {
        int r = matrix.length;
        int c = matrix[0].length;
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                if(matrix[i][j]==0){
                    setzero(i,j, matrix);
                }
            }
        }
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                if(matrix[i][j]== -1001) matrix[i][j] = 0;
            }
        }
    }
}