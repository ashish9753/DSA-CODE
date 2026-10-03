class Solution {
    public int total = 0;
    public void helper(int[] nums, int idx, List<Integer> temp){
        if(idx >= nums.length){
            int xor = 0;
            for(int i = 0; i<temp.size(); i++){
                xor ^= temp.get(i);
            }
            total += xor;

            return;
        }

        temp.add(nums[idx]);
        helper(nums, idx+1, temp);
        temp.remove(temp.size()-1);
        helper(nums, idx+1, temp);
    }
    public int subsetXORSum(int[] nums) {
        List<Integer> temp = new ArrayList<>();
        helper(nums, 0, temp);

        return total;
    }
}