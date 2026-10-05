class Solution {
    public void helper(int k, int n, int val, List<Integer> temp, List<List<Integer>> result){
        if(n == 0 && temp.size() == k){
            result.add(new ArrayList<>(temp));
            return;
        }
        if(temp.size() > k || n < 0) return;

        for(int i = val; i<=9; i++){
            temp.add(i);
            helper(k, n-i, i+1, temp, result);
            temp.remove(temp.size()-1);
        }

    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<Integer> temp = new ArrayList<>();

        List<List<Integer>> result = new ArrayList<>();

        helper(k, n, 1, temp, result);

        return result;
    }
}