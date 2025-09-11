class Solution {
    static void helper(int[] arr, int idx, List<List<Integer>> res, List<Integer> temp){
        res.add(new ArrayList<>(temp));
        for(int i=idx; i<arr.length; i++){
            // skip duplicates
            if(i != idx && arr[i] == arr[i-1]) continue;
            temp.add(arr[i]);
            helper(arr, i+1, res, temp);
            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        helper(nums, 0, result, temp);
        return result; 
    }
}