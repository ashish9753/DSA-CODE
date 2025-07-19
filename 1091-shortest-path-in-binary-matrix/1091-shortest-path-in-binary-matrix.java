class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1) return -1;

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0, 0});
        grid[0][0] = 1; // mark as visited with path length 1

        int[][] directions = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},          {0, 1},
            {1, -1},  {1, 0}, {1, 1}
        };

        while(!q.isEmpty()) {
            int[] curr = q.poll();
            int row = curr[0], col = curr[1];
            int dist = grid[row][col];

            if(row == n - 1 && col == n - 1) return dist;

            for(int[] dir : directions) {
                int newRow = row + dir[0];
                int newCol = col + dir[1];

                if(newRow >= 0 && newCol >= 0 && newRow < n && newCol < n && grid[newRow][newCol] == 0) {
                    q.offer(new int[]{newRow, newCol});
                    grid[newRow][newCol] = dist + 1; // mark visited with path length
                }
            }
        }

        return -1;
    }
}
