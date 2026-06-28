class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] DP = new int[n];

        Arrays.fill(DP, 1);

        for(int i = 1; i < n; i++){
            for(int j = 0; j<i; j++){
                if(nums[j] < nums[i]){
                    if(DP[j] + 1 >  DP[i]){
                        DP[i] = DP[j]+1;
                    }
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