class Solution {
    static void helper(int[] arr, boolean[] check, List<Integer> temp, List<List<Integer>> res ){
        if(temp.size() == arr.length){
            res.add(new ArrayList<>(temp));
        }
        for(int i=0; i<arr.length; i++){
            if(check[i] != true){
                check[i] = true;
                temp.add(arr[i]);
                helper(arr, check, temp, res);
                temp.remove(temp.size()-1);
                check[i] = false;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        boolean[] check = new boolean[nums.length];
        helper(nums, check, temp, result );
        return result;
    }
}