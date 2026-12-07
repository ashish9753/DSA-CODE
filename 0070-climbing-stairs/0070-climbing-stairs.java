class Solution {
    public int climbStairs(int n) {
        int[] DP = new int[n];

        if(n == 1 || n == 2) return n;

        DP[0] = 1;
        DP[1] = 2;
        
        for(int i = 2; i<n; i++){
            DP[i] = DP[i-1]+DP[i-2];
        }

        return DP[n-1];
    }
}



//memo

// class Solution {
//     public int helper(int n, int[] DP){
//         if(n <= 2) return n;
//         if(DP[n] != -1) return DP[n];

//         return DP[n] = helper(n - 1, DP) + helper(n - 2, DP);
//     }
//     public int climbStairs(int n) {
//         int[] DP = new int[n+1];

//         Arrays.fill(DP, -1);
//         return helper(n, DP);
//     }
// }