class Solution {
    public void helper(int[] arr, int idx, int target, List<Integer> temp, List<List<Integer>> result ){
        if(target == 0){
            result.add(new ArrayList<>(temp));
            return;
        }

        if(target < 0 || idx >= arr.length) return;

        temp.add(arr[idx]);

        helper(arr, idx, target-arr[idx], temp, result);

        temp.remove(temp.size() - 1);

        helper(arr, idx + 1, target, temp, result);

    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();

        helper(candidates, 0, target, temp, result);

        return result;
    }
}