class Solution {
    class Pair {
        int r;
        int c;
        int t;

        Pair(int r, int c, int t) {
            this.r = r;
            this.c = c;
            this.t = t;
        }
    }

    public int orangesRotting(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;

        boolean[][] visited = new boolean[r][c];
        Queue<Pair> q = new LinkedList<>();
        int ans = 0;
        int fresh = 0;

        //push all rotten in queue 1st;
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                if(grid[i][j] == 2){
                    q.offer(new Pair(i, j, 0));
                    visited[i][j] = true;
                }
                else if(grid[i][j] == 1){
                    fresh++; //count fresh oranges
                }
            }
        }

        int count = 0;

        //bfs now;
        int[] dr = {-1, 0, 1, 0}; //delta row
        int[] dc = {0, 1, 0, -1}; //delta column

        while(!q.isEmpty()){
            Pair curr = q.poll();
            int i = curr.r;
            int j = curr.c;
            int time = curr.t;

            ans = Math.max(ans, time);

            // 4 directions
            for(int k = 0; k < 4; k++){
                int ni = i + dr[k]; //new i
                int nj = j + dc[k]; //new j

                if(ni >= 0 && ni < r && nj >= 0 && nj < c 
                   && visited[ni][nj] == false && grid[ni][nj] == 1){

                    visited[ni][nj] = true;
                    count++;
                    q.offer(new Pair(ni, nj, time + 1));
                }
            }
        }

        if (count != fresh) return -1;
        return ans;
    }
}