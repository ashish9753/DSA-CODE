class Solution {
    static void helper(int[] arr, int target, int index, List<Integer> temp, List<List<Integer>> res) {
        // base case
        if (target == 0) {
            res.add(new ArrayList<>(temp));
            return;
        }
        if (index == arr.length || target < 0) {
            return;
        }

        // include current number
        temp.add(arr[index]);
        helper(arr, target - arr[index], index, temp, res); // stay on same index because we can reuse
        temp.remove(temp.size() - 1);

        // exclude current number
        helper(arr, target, index + 1, temp, res);
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        helper(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }
}
