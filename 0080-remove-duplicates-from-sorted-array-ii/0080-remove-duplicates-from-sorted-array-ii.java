class Solution {
    public int removeDuplicates(int[] nums) {
        int j = 0;
        int count = 1;
        int n = nums.length;
        
        for(int i = 1; i<n; i++){
            if(count > 0 && nums[i]== nums[j]){
                nums[++j] = nums[i];
                count--;
            }
            else if(nums[i] != nums[j]){
                nums[++j] = nums[i];
                count = 1;
            }
        }

        return j+1;
    }
}