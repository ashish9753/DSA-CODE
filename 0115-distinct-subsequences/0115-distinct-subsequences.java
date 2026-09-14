class Solution {
    public int numDistinct(String s, String t) {
        int r = s.length();
        int c = t.length();
        int[][] DP = new int[r+1][c+1];

        for(int j = 0; j<=r; j++){
            DP[j][0] = 1;
        }

        

        for(int i = 1; i<=r; i++){
            for(int j = 1; j<=c; j++){

                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    DP[i][j] = DP[i - 1][j - 1] + DP[i - 1][j];
                } else {
                    DP[i][j] = DP[i - 1][j];
                }
            }
        }


        return DP[r][c];
    }
}