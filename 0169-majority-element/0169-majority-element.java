class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int max = nums[0];
        for(int num: nums){
            if(max == num){
                count++;
            }
            else if(max != num){
                count--;
            }
            if(count == 0){
                max = num;
                count++;
            }
        }
        return max;
    }
}