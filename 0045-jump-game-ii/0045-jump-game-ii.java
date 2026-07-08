class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int jump = 0;
        int stop = 0;
        int max_jump = 0;
        for(int i = 0; i<n-1; i++){
            max_jump = Math.max(max_jump,nums[i]+i);
            if(i == stop){
                jump++;
                stop = max_jump;
            }
        }
        return jump;
    }
}
