class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        List<Integer> result = new ArrayList<>();
        int small = 0;
        int total = 0;
        int n = nums.length;
        for(int i=0; i<n; i++){
            if(nums[i] < target) small++;
            if(nums[i] == target) total++;
        }
        for(int i = 0; i<total; i++){
            result.add(small);
            small++;
        }
        return result;
    }
}