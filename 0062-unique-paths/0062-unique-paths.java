// TABULATION WAY 

// class Solution {
//     public int uniquePaths(int m, int n) {
//         int[][] DP = new int[n][m];
        
//         for(int i = 0; i < n; i ++){
//             for(int j = 0; j<m; j++){
//                 if(i==0 || j==0) DP[i][j] = 1;
//                 else{
//                     DP[i][j] = DP[i][j-1] + DP[i-1][j];
//                 }
//             }
//         }
//         return DP[n-1][m-1];
//     }
// }

// TABULATION WAY with space optimization.

class Solution {
    public int uniquePaths(int m, int n) {
        int[][] DP = new int[2][n];
        
        for(int i = 0; i<n; i++){
            DP[0][i] = 1;
            DP[1][i] = 1;
        }
        for(int i = 1; i<m; i++){
            for(int j = 1; j<n; j++){
                DP[1][j] = DP[1][j-1] + DP[0][j];
            }
            for(int k = 1; k<n; k++){
                DP[0][k] = DP[1][k];
            }
        }
        return DP[1][n-1];
    }
}


// //MEMO WAY
// class Solution {
//     public int helper(int m, int n, int[][] DP){
//         if(m == 0 && n == 0) return 1;
//         if(m < 0 || n < 0) return 0;
//         if(DP[m][n] != -1) return DP[m][n];
//         return DP[m][n] = (helper(m -1, n, DP) + helper(m, n-1, DP));
//     }
//     public int uniquePaths(int m, int n) {
//         int[][] DP = new int[m][n];
        
//         for (int[] row : DP) {
//             Arrays.fill(row, -1);
//         }

//         return helper(m-1 , n-1, DP);
//     }
// }