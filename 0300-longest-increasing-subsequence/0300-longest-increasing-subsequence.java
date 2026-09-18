class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int [] DP = new int[n];

        Arrays.fill(DP, 1);

        for(int j = 1; j<n; j++){
            for(int i = 0; i<j; i++){
                if(nums[j] > nums[i]){
                    DP[j] = Math.max(DP[j], 1 + DP[i]);
                }
            }
        }

        int max = 0;
        for(int i: DP){
            max = Math.max(max, i);
        }

        return max;
    }
}