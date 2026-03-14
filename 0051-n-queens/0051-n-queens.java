class Solution {

    public boolean isSafe(char[][] board, int row, int col, int n){

        // column check
        for(int i = 0; i < row; i++){
            if(board[i][col] == 'Q') return false;
        }

        // left diagonal
        for(int i = row-1, j = col-1; i >= 0 && j >= 0; i--, j--){
            if(board[i][j] == 'Q') return false;
        }

        // right diagonal
        for(int i = row-1, j = col+1; i >= 0 && j < n; i--, j++){
            if(board[i][j] == 'Q') return false;
        }

        return true;
    }

    public void nQueens(int n, int row, char[][] board, List<List<String>> result){

        if(row == n){
            List<String> temp = new ArrayList<>();
            for(char[] r : board){
                temp.add(new String(r));
            }
            result.add(temp);
            return;
        }

        for(int col = 0; col < n; col++){
            if(isSafe(board, row, col, n)){

                board[row][col] = 'Q';

                nQueens(n, row + 1, board, result);

                board[row][col] = '.';
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {

        List<List<String>> result = new ArrayList<>();

        char[][] board = new char[n][n];

        for(int i = 0; i < n; i++){
            Arrays.fill(board[i], '.');
        }

        nQueens(n, 0, board, result);

        return result;
    }
}