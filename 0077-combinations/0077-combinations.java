class Solution {
    public void helper(int n, int k, int start, List<List<Integer>> result, List<Integer> temp){
        if(k == 0){
            result.add(new ArrayList<>(temp));
            return;
        }
        
        for(int i = start; i <= n; i++){
            temp.add(i);
            helper(n, k-1, i+1, result, temp);
            temp.remove(temp.size()-1);
        }
    }

    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        helper(n, k, 1, result, temp);
        return result;
    }
}