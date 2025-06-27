class Solution {
    public int findDuplicate(int[] nums) {
        int n = nums.length;
        int i =0;
        while(i< n){
            int ci = nums[i]-1;
            if(nums[i] != nums[ci]){
                int temp = nums[i];
                nums[i] = nums[ci];
                nums[ci] = temp;
            }
            else{
                i++;
            }
        }
        for(int j=0; j<n; j++){
            if(nums [j] != j+1){
                return nums[j];
            }
        }
        return -1;
    }
}