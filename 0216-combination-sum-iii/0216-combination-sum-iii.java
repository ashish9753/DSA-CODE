class Solution {
    public void helper(int k, int n, int idx, List<List<Integer>> result, List<Integer> temp){
        if(n == 0 && temp.size() == k){
            result.add(new ArrayList<>(temp));
            return;
        }
        for(int i = idx; i<=9; i++){
            if(n - i < 0) break; 
            temp.add(i);
            helper(k, n-i, i+1, result, temp);
            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        helper(k, n, 1, result, temp);
        return result;
    }
}