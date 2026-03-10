class Solution {
    static void helper(int[] arr, int target, int idx, List<Integer> temp, List<List<Integer>> result){
        if(target == 0){
            result.add(new ArrayList<>(temp));
            return;
        }
        for(int i = idx; i<arr.length; i++){
            if(i > idx && arr[i] == arr[i - 1]) continue;
            if(target < arr[i]) break;

            temp.add(arr[i]);
            helper(arr, target-arr[i], i+1, temp, result);
            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        helper(candidates, target, 0, temp, result);
        return result;
    }
}