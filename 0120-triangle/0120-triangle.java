class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {

        int n = triangle.size(); 
        int m = triangle.get(n-1).size();


        int[][] DP = new int[n][m];

        for(int i = 0; i<n; i++){
            Arrays.fill(DP[i], Integer.MAX_VALUE);
        }

        for(int i = 0; i < triangle.get(0).size(); i++){
            DP[0][i] = triangle.get(0).get(i);
        }

        for(int i = 1; i<n; i++){
            for(int j = 0; j< triangle.get(i).size(); j++){
                int tl = (j == 0) ? Integer.MAX_VALUE : DP[i-1][j-1];
                int top = DP[i-1][j];

                DP[i][j] = (Math.min(tl, top)) + triangle.get(i).get(j);

            }
        }

        int min = Integer.MAX_VALUE;

        for(int i = 0; i< DP[0].length; i++){
            min = Math.min(min, DP[DP.length-1][i]);
        }

        return min;
    }
}