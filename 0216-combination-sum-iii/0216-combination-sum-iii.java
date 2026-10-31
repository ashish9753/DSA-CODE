class Solution {
    public void helper(int i, int k, int n, List<Integer> temp, List<List<Integer>> result){
        if(n == 0 && temp.size() == k){
            result.add(new ArrayList<>(temp));
            return;
        }

        if(n < 0 || temp.size() > k) return;

        for(int j = i; j<= 9; j++){
            temp.add(j);
            helper(j+1, k, n-j, temp, result);

            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();

        helper(1, k, n, temp, result);

        return result;
    }
}