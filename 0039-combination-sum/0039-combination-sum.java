class Solution {
    public void helper(int[] arr, int target, int idx, List<List<Integer>> result, List<Integer> temp){

        if(target == 0){
            result.add(new ArrayList<>(temp));
            return;
        }
        if(target < 0 || idx >= arr.length) return;

        temp.add(arr[idx]);
        helper(arr, target-arr[idx], idx, result, temp);
        temp.remove(temp.size()-1);
        helper(arr, target, idx+1, result, temp);

    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        helper(candidates, target,0, result, temp);

        return result;
    }
}