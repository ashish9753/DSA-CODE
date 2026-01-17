class Solution {
    public int dominantIndex(int[] nums) {
        int largest = -1;
        int answer = -1;
        for(int i = 0; i<nums.length; i++){
            if(nums[i] > largest){
                largest = nums[i];
                answer = i;
            }
        }
        for(int i = 0; i<nums.length; i++){
            if(nums[i]*2 > largest && i != answer) return -1;
        }
        return answer;
    }
}