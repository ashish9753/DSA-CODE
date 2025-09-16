class Solution {
    static void helper(int[] arr, int target,int idx, List<List<Integer>> result, List<Integer> temp){
        if(target == 0){
            result.add(new ArrayList<>(temp));
            return;
        }
        for (int i = idx; i < arr.length; i++) {
            // skip duplicates
            if (i > idx && arr[i] == arr[i - 1]) continue;

            if (arr[i] > target) break;
            
            temp.add(arr[i]);
            helper(arr, target - arr[i], i + 1, result, temp); 
            temp.remove(temp.size() - 1);
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        List<Integer> temp = new ArrayList<>();
        helper(candidates, target,0, result, temp);
        return result;
    }
}