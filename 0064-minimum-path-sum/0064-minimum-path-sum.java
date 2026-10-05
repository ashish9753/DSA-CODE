class Solution {
    public int minPathSum(int[][] grid) {
        int r = grid.length; 
        int c = grid[0].length;

        int[][] DP = new int[r][c];

        for(int i = 0; i<r; i++){
            for(int j = 0; j<c; j++){

                if(i == 0 && j == 0){
                    DP[i][j] = grid[i][j];
                    continue;
                }

                int top = i == 0 ? Integer.MAX_VALUE: DP[i-1][j];
                int left = j == 0 ? Integer.MAX_VALUE: DP[i][j-1];

                DP[i][j] = Math.min(top, left) + grid[i][j];
            }
        }

        return DP[r-1][c-1];
    }
}