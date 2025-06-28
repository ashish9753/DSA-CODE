class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int max = nums[0];
        for(int i=0; i<nums.length; i++){
            if(max == nums[i]){
                count++;
            }
            else if(max != nums[i]){
                count--;
            }
            if(count == 0){
                max = nums[i];
                count = 1;
            }
        }
        return max;
    }
}