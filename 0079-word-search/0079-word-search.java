class Solution {
    public boolean helper(char[][] board, int r, int c, String word, int idx){
        if(idx == word.length()) return true;

        int n = board.length;
        int m = board[0].length;

        if(r < 0 || c < 0 || r >= n || c >= m) return false;
        if(board[r][c] != word.charAt(idx)) return false;

        char curr = board[r][c];
        board[r][c] = '₹';

        boolean found = helper(board, r-1, c, word, idx+1) || 
        helper(board, r+1, c, word, idx+1) ||
        helper(board, r, c-1 ,word, idx+1) ||
        helper(board, r, c+1, word, idx+1);

        board[r][c] = curr;
        return found;

    }

    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] == word.charAt(0) && helper(board, i, j, word, 0)) {
                    return true;
                }
            }
        }
        return false;
    }
}