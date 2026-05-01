class Solution {

    public void DFS(int row, int col, char[][] grid){
        int r = grid.length;
        int c = grid[0].length;

        if(row < 0 || col < 0 || row >= r || col >= c || grid[row][col] == '0'){
            return;
        }
        //marked
        grid[row][col] = '0';

        DFS(row+1, col, grid);//up
        DFS(row-1, col, grid);//down
        DFS(row, col+1, grid);//right
        DFS(row, col-1, grid);//left    

    }

    public int numIslands(char[][] grid) {
        int count = 0;
        int r = grid.length;
        int c = grid[0].length;

        for(int row = 0; row < r; row++){
            for(int col = 0; col < c; col++){
                if(grid[row][col] == '1'){
                    count++;
                    DFS(row, col, grid);
                }
            }
        }
        return count;
    }
}