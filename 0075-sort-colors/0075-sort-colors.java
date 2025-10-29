class Solution {
    static void swap(int[] nums, int a, int b){
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }
    public void sortColors(int[] nums) {
        int lo = 0;
        int hi = nums.length-1;
        int mid = 0;
        while(mid <= hi){
            if(nums[mid] == 0){
                swap(nums, mid, lo);
                lo++;
                mid++;
            }
            else if(nums[mid] == 1){
                mid++;
            }
            else{
                swap(nums, mid, hi);
                hi--;
            }
        }
    }
}