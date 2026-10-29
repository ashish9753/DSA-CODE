class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean inc = true;

        for(int i = 1; i<nums.length; i++){
            if(nums[i] > nums[i-1]){
                inc = true;
                break;
            }
            else if(nums[i] < nums[i-1]){
                inc = false;
                break;
            }
        }


        for (int i = 1; i < nums.length; i++) {
            if (inc && nums[i] < nums[i - 1])
                return false;

            if (!inc && nums[i] > nums[i - 1])
                return false;
        }

        return true;
    }
}