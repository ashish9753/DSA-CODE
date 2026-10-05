class Solution {
    public int helper(int[][] grid, int r, int c, int[][] DP){
        if(r == 0 && c == 0){
            return DP[r][c];
        }

        if(r < 0 || c < 0) return Integer.MAX_VALUE;

        if(DP[r][c] != -1) return DP[r][c];

        return DP[r][c] = grid[r][c] + Math.min(helper(grid, r-1, c, DP), helper(grid, r, c-1, DP));

    }
    public int minPathSum(int[][] grid) {
        int r = grid.length-1;
        int c = grid[0].length-1;

        int[][] DP = new int[r+1][c+1];

        for(int i = 0; i<=r; i++){
            Arrays.fill(DP[i], -1);
        }

        DP[0][0] = grid[0][0];

        return helper(grid, r, c, DP);
    }
}







//tabulation;

// Class Solution {
//     public int minPathSum(int[][] grid) {
//         int r = grid.length; 
//         int c = grid[0].length;

//         int[][] DP = new int[r][c];

//         for(int i = 0; i<r; i++){
//             for(int j = 0; j<c; j++){

//                 if(i == 0 && j == 0){
//                     DP[i][j] = grid[i][j];
//                     continue;
//                 }

//                 int top = i == 0 ? Integer.MAX_VALUE: DP[i-1][j];
//                 int left = j == 0 ? Integer.MAX_VALUE: DP[i][j-1];

//                 DP[i][j] = Math.min(top, left) + grid[i][j];
//             }
//         }

//         return DP[r-1][c-1];
//     }
// }