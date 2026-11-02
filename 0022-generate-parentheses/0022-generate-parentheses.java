class Solution {
    public void helper(int n, String temp, int open, int close, List<String> result){
        if(temp.length() == n*2){
            result.add(temp);
            return;
        }

        if(open < n){
            helper(n, temp+"(", open+1, close, result);
        }
        if(close < open){
            helper(n, temp+")", open, close+1, result);

        }

    }
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();

        helper(n, "", 0, 0, result);

        return result;
    }
}