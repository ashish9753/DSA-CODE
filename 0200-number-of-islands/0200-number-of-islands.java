class Solution {
    void DFS(char[][] grid, int i, int j, int r, int c){
        if(i < 0 || j < 0 || i >= r || j >= c || grid[i][j] == '0'){
            return;
        }

        grid[i][j] = '0';

        DFS(grid, i+1, j, r, c); // down
        DFS(grid, i-1, j, r, c); // up
        DFS(grid, i, j+1, r, c); // right
        DFS(grid, i, j-1, r, c); // left
    }

    public int numIslands(char[][] grid) {
        int r = grid.length;
        if (r == 0) return 0;
        int c = grid[0].length;
        
        int ans = 0;
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                if(grid[i][j] == '1'){
                    DFS(grid, i, j, r, c);
                    ans++;
                }
            }
        }
        return ans;
    }
}
