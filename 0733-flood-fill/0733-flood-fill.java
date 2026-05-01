class Solution {
    public void DFS(int[][] image, int sr, int sc, int oldColor, int color){
        int r = image.length;
        int c = image[0].length;

        if(sr < 0 || sc < 0 || sr >= r || sc >= c || image[sr][sc] != oldColor){
            return;
        }

        image[sr][sc] = color;
        
        DFS(image, sr+1, sc, oldColor, color);
        DFS(image, sr-1, sc, oldColor, color);
        DFS(image, sr, sc+1, oldColor, color);
        DFS(image, sr, sc-1, oldColor, color);

    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int oldColor = image[sr][sc];
        if(oldColor != color){
            DFS(image, sr, sc, oldColor, color);
        }
        return image;
    }
}