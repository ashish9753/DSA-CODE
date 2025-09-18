class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        int i = 0;
        while(i < nums.length){
            int currectIndex = nums[i]-1;
            
            if(nums[i] == nums[currectIndex]){
                i++;
            }
            else{
                int temp = nums[i];
                nums[i] = nums[currectIndex];
                nums[currectIndex] = temp;
            }
        }
        List<Integer> result = new ArrayList<>();
        for(int j=0; j<nums.length; j++){
            if(nums[j]-1 != j){
                result.add(nums[j]);
            }
        }
        return result;
    }
}