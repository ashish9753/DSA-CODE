class Solution {
    void fun(int[] nums, int start , List<Integer> temp, List<List<Integer>> res){
        res.add(new ArrayList<>(temp)); // add current subset
        for (int i = start; i < nums.length; i++) {
            // skip duplicates
            if (i > start && nums[i] == nums[i - 1]) continue;

            temp.add(nums[i]);              
            fun(nums, i + 1, temp, res);    
            temp.remove(temp.size() - 1);   // backtrack
        }
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums); 
        List<List<Integer>> res = new ArrayList<>();
        fun(nums, 0, new ArrayList<>(), res);
        return res;
    }
}
