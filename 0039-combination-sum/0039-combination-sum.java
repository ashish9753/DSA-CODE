class Solution {
    public void helper(List<List<Integer>> result, List<Integer> temp, int idx, int target, int[] arr){ 
        if(target == 0){
            result.add(new ArrayList<>(temp));
            return;
        }
        if(idx >= arr.length || target < 0) return;
        temp.add(arr[idx]);
        helper(result, temp , idx, target-arr[idx], arr);
        temp.remove(temp.size()-1);
        helper(result, temp, idx+1, target, arr);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        helper(result, temp, 0, target, candidates);
        return result;
    }
}