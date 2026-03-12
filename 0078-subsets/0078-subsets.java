class Solution {
    public void helper(int[] arr, int idx, List<List<Integer>> result, List<Integer> temp){
        if(idx >= arr.length){
            result.add(new ArrayList<>(temp));
            return;
        }
        temp.add(arr[idx]);
        helper(arr, idx+1, result, temp);
        temp.remove(temp.size()-1);
        helper(arr, idx+1, result, temp);
    }
    public List<List<Integer>> subsets(int[] nums) {
        Arrays.sort(nums);  
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        helper(nums, 0, result, temp);
        return result;
    }
}
