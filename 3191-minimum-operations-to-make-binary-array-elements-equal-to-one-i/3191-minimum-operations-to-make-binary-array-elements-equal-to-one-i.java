class Solution {
    public void flip(int[] arr, int idx){
        for(int i = idx; i<idx+3; i++){
            arr[i] = arr[i] == 0 ? 1: 0;
        }
    }
    public int minOperations(int[] nums) {
        int count = 0;

        for(int i = 0; i<nums.length-2; i++){
            if(nums[i] == 0){
                count++;
                flip(nums, i);
            }
        }

        for(int i: nums){
            if(i == 0) return -1;
        }

        return count;
    }
}