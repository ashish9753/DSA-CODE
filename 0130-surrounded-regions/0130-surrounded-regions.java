class Solution {
    public void dfs(char[][] board, int row, int col, boolean[][] visited, int[] deltarow, int[] deltacol){

        visited[row][col] = true;
        int r = board.length;
        int c = board[0].length;

        for(int i = 0; i<4; i++){
            int nrow = row + deltarow[i];
            int ncol = col + deltacol[i];
            if(nrow >= 0 && nrow < r && ncol >= 0  && ncol < c && visited[nrow][ncol] == false && board[nrow][ncol] == 'O' ){
                dfs(board, nrow, ncol, visited, deltarow, deltacol);
            }
        }
    }

    public void solve(char[][] board) {
        int r = board.length;
        int c = board[0].length;
        int[] deltarow = {-1, 0, +1, 0};
        int[] deltacol = {0, 1, 0, -1};
        boolean[][] visited = new boolean[r][c];

        //for 1st and last Row;
        for(int i = 0; i< c; i++){
            
            //1st row
            if(visited[0][i] == false && board[0][i] == 'O'){
                dfs(board, 0, i, visited, deltarow, deltacol);
            }
            //last row
            if(visited[r-1][i] == false && board[r-1][i] == 'O'){
                dfs(board, r-1, i, visited, deltarow, deltacol);
            }
        }

        //for 1st and last column;
        for(int i = 0; i<r; i++){

            //1st column;
            if(visited[i][0] == false && board[i][0] == 'O'){
                dfs(board, i , 0, visited, deltarow, deltacol);
            }
            
            //last column;
            if(visited[i][c-1] == false && board[i][c-1] == 'O'){
                dfs(board, i, c-1 , visited, deltarow, deltacol);
            }

        }

        // Step 2: Convert surrounded regions
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                if(board[i][j] == 'O' && !visited[i][j]){
                    board[i][j] = 'X';
                }
            }
        }
    }
}