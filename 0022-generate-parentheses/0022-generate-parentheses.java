class Solution {
    public void helper(int n, List<String> result, String s, int open, int close){
        if(s.length() == n*2){
            result.add(s);
            return;
        }

        if(open < n){
            helper(n , result, s+"(", open +1, close);
        }
        if(close < open){
            helper(n, result, s+")", open, close+1);
        }
    }
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        helper(n, result, "",0, 0);

        return result;
    }
}