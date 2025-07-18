class Solution {
    int DFS(int[][] grid, int i, int j, int r, int c){
        if(i < 0 || j < 0 || i >= r || j >= c || grid[i][j] == 0){
            return 0;
        }

        grid[i][j] = 0; 
        int area = 1;

        area += DFS(grid, i+1, j, r, c); // down
        area += DFS(grid, i-1, j, r, c); // up
        area += DFS(grid, i, j+1, r, c); // right
        area += DFS(grid, i, j-1, r, c); // left

        return area;
    }

    public int maxAreaOfIsland(int[][] grid) {
        int r = grid.length;
        if (r == 0) return 0;
        int c = grid[0].length;

        int maxArea = 0;

        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                if(grid[i][j] == 1){
                    int area = DFS(grid, i, j, r, c);
                    maxArea = Math.max(maxArea, area);
                }
            }
        }
        return maxArea;
    }
}
