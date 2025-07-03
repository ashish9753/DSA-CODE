class Solution {
    void fun(int[] nums, int start, List<Integer> temp, List<List<Integer>> res) {
        res.add(new ArrayList<>(temp)); // add current subset
        for (int i = start; i < nums.length; i++) {
            temp.add(nums[i]);              // include nums[i]
            fun(nums, i + 1, temp, res);    // recurse
            temp.remove(temp.size() - 1);   // backtrack
        }
    }

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        fun(nums, 0, temp, res);
        return res;
    }
}
