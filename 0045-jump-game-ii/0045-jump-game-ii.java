class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int jump = 0;
        int stop = 0;
        int fas = 0;
        for(int i = 0; i<n-1; i++){
            fas = Math.max(fas,nums[i]+i);
            if(i == stop){
                jump++;
                stop = fas;
            }
        }
        return jump;
    }
}
