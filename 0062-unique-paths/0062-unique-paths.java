class Solution {
    public int helper(int m, int n, int[][] DP){
        if(n == 1 || m == 1) return 1;

        if(DP[m][n] != -1) return DP[m][n];

        return DP[m][n] = helper(m, n-1, DP) + helper(m-1, n, DP);

    }
    public int uniquePaths(int m, int n) {
        int[][] DP = new int[m+1][n+1];

        for(int i = 0; i<=m; i++){
            Arrays.fill(DP[i], -1);
        }

        return helper(m, n, DP);
    }
}


// class Solution {
//     public int uniquePaths(int m, int n) {
//         int[][] DP = new int[m][n];

//         for(int i  = 0; i<m; i++){
//             for(int j = 0; j<n; j++){
//                 if(i == 0 || j == 0){
//                     DP[i][j] = 1;
//                 }
//                 else{
//                     DP[i][j] = DP[i-1][j] + DP[i][j-1];
//                 }
//             }
//         }

//         return DP[m-1][n-1];
//     }
// }
