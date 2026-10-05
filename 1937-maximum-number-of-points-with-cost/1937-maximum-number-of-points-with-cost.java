class Solution {
    public long maxPoints(int[][] points) {
        int r = points.length;
        int c = points[0].length;

        long[][] dp = new long[r][c];

        // First row
        for (int j = 0; j < c; j++) {
            dp[0][j] = points[0][j];
        }

        for (int i = 1; i < r; i++) {

            // Left -> Right
            long best = Long.MIN_VALUE;

            for (int j = 0; j < c; j++) {

                if (j == 0) {
                    best = dp[i - 1][j];
                } else {
                    best = Math.max(best - 1, dp[i - 1][j]);
                }

                dp[i][j] = points[i][j] + best;
            }

            // Right -> Left
            best = Long.MIN_VALUE;

            for (int j = c - 1; j >= 0; j--) {

                if (j == c - 1) {
                    best = dp[i - 1][j];
                } else {
                    best = Math.max(best - 1, dp[i - 1][j]);
                }

                dp[i][j] = Math.max(
                    dp[i][j],
                    points[i][j] + best
                );
            }
        }

        long ans = Long.MIN_VALUE;

        for (int j = 0; j < c; j++) {
            ans = Math.max(ans, dp[r - 1][j]);
        }

        return ans;
    }
}