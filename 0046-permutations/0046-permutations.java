class Solution {
    public void helper(int[] nums,int idx, boolean[] check, List<Integer> temp, List<List<Integer>> result){
        if(temp.size() >= nums.length){
            result.add(new ArrayList<>(temp));
            return;
        }

        for(int i = 0; i<nums.length; i++){
            if(check[i] == false){
                temp.add(nums[i]);
                check[i] = true;
                helper(nums, i+1, check, temp, result);
                temp.remove(temp.size()-1);
                check[i] = false;
            }
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        int n = nums.length;
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        boolean[] check = new boolean[n];

        helper(nums, 0, check, temp, result);

        return result;
    }
}