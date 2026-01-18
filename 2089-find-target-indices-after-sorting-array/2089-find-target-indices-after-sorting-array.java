class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        List<Integer> result = new ArrayList<>();
        int less = 0;
        int max = 0;
        for(int i = 0; i<nums.length; i++){
            if(nums[i] < target){
                less++;
            }
            else if(nums[i]>target){
                max++;
            }
        }
        for(int i = less; i<nums.length-max; i++){
            result.add(i);
        }
        return result;
    }
}