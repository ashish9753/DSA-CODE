class Solution {
    public int helper(int[] arr, int idx, int[] DP){
        if(idx >= arr.length) return 0;
        if(DP[idx] != -1) return DP[idx];

        int take = arr[idx] + helper(arr, idx+2, DP);
        int notTake = helper(arr, idx+1, DP);

        return DP[idx] = Math.max(take, notTake);
    }
    public int rob(int[] nums) {
        int[] DP = new int[nums.length];

        Arrays.fill(DP, -1);
        return Math.max(helper(nums, 0, DP), helper(nums, 1, DP));
    }
}