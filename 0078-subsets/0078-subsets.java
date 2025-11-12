class Solution {
    static void helper(int[] nums, List<Integer> temp, List<List<Integer>> result, int idx){
        if(idx == nums.length){
            result.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[idx]);
        helper(nums, temp, result, idx+1);
        temp.remove(temp.size()-1);
        helper(nums, temp, result, idx+1);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        helper(nums, temp, result, 0);
        return result;
    }
}