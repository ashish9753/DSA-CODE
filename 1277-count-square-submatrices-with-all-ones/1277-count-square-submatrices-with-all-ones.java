class Solution {
    public int countSquares(int[][] matrix) {
        int n = matrix.length; 
        int m = matrix[0].length;

        int[][] DP = new int[n][m];
        for(int i = 0; i<1; i++){
            for(int j = 0; j<m; j++){
                DP[i][j] = matrix[i][j];
            }
        }
        for(int i = 0; i<n; i++){
            for(int j = 0; j<1; j++){
                DP[i][j] = matrix[i][j];
            }
        }

        for(int i = 1; i<n; i++){
            for(int j=1; j<m; j++){
                if(matrix[i][j] == 1){
                    int min = Math.min(Math.min(DP[i-1][j], DP[i][j-1]), DP[i-1][j-1]);
                    DP[i][j] = min+1;
                }
            }
        }
        int sum = 0; //total sum fo all elemet is our answer;
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m; j++){
                sum += DP[i][j];
            }
        }
        return sum;
    }
}