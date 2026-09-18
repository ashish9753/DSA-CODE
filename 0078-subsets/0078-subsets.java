class Solution {
    public void helper(int[] nums, int idx, List<Integer> temp, List<List<Integer>> result){
        if(idx >= nums.length){
            result.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[idx]);
        helper(nums, idx +1, temp, result);
        temp.remove(temp.size()-1);
        helper(nums, idx+1, temp, result);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> temp  = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();

        helper(nums, 0, temp, result);

        return result;
    }
}