class Solution {
    public int helper(String s, String t, int idx1, int idx2, int[][] DP){
        if(idx2 >= t.length()) return 1;

        if(idx1 >= s.length()) return 0;

        if(DP[idx1][idx2] != -1) return DP[idx1][idx2];

        
        if (s.charAt(idx1) == t.charAt(idx2)) {
            return DP[idx1][idx2] =
                helper(s, t, idx1 + 1, idx2 + 1, DP)
                + helper(s, t, idx1 + 1, idx2, DP);
        }

        return DP[idx1][idx2] = helper(s, t, idx1 + 1, idx2, DP);
    }


    public int numDistinct(String s, String t) {
        int[][] DP = new int[s.length()][t.length()];

        for(int i = 0; i<s.length(); i++){
            Arrays.fill(DP[i], -1);
        }

        return helper(s, t, 0, 0, DP);
    }
}