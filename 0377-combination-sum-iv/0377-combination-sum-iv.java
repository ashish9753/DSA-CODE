class Solution {
    public int helper(int[] nums, int target, int idx, int[][] DP){
        if(target == 0) return 1;
        if(idx >= nums.length || target < 0) return 0;
        if (DP[idx][target] != -1) return DP[idx][target];

        int take = helper(nums, target-nums[idx], 0, DP);
        int notTake = helper(nums, target, idx+1, DP);

        return DP[idx][target] = take + notTake;
    }
    public int combinationSum4(int[] nums, int target) {
        int[][] DP = new int[201][1001];
        for(int i = 0; i <nums.length; i++){
            Arrays.fill(DP[i], -1);
        }
        return helper(nums, target,0, DP);
    }
}