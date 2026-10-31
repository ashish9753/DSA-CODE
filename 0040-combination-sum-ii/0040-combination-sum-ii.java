class Solution {
    public void helper(int[] arr, int idx, int target, List<Integer> temp, List<List<Integer>> result){
        if(target == 0){
            result.add(new ArrayList<>(temp));
            return;
        }

        if(target < 0 || idx >= arr.length) return;

        for(int i = idx; i<arr.length; i++){
            if(i > idx && arr[i] == arr[i-1]) continue;
            temp.add(arr[i]);

            helper(arr, i+1, target-arr[i], temp, result);

            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);

        List<Integer> temp = new ArrayList<>();

        List<List<Integer>> result = new ArrayList<>();

        helper(candidates, 0, target, temp, result);

        return result;
    }
}