class Solution {
    static void helper(int[] arr, int target, int idx, List<Integer> temp, List<List<Integer>> result){

        if(target == 0){
            result.add(new ArrayList<>(temp));
            return;
        }
        if(idx == arr.length || target < 0) return;
        temp.add(arr[idx]);
        helper(arr, target-arr[idx] ,idx , temp, result);
        temp.remove(temp.size()-1);
        helper(arr, target, idx+1, temp, result);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        helper(candidates, target, 0, temp, result);
        return result;
    }
}