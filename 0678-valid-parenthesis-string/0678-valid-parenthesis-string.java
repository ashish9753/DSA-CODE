class Solution {

    public boolean helper(String s, int balance, int idx, Boolean[][] dp) {

        if (balance < 0) return false;

        if (idx == s.length()) {
            return balance == 0;
        }

        if (dp[idx][balance] != null) {
            return dp[idx][balance];
        }

        char ch = s.charAt(idx);

        boolean ans;

        if (ch == '(') {
            ans = helper(s, balance + 1, idx + 1, dp);
        } 
        else if (ch == ')') {
            ans = helper(s, balance - 1, idx + 1, dp);
        } 
        else { // '*'

            // '*' = '('
            boolean open = helper(s, balance + 1, idx + 1, dp);

            // '*' = ')'
            boolean close = helper(s, balance - 1, idx + 1, dp);

            // '*' = empty
            boolean empty = helper(s, balance, idx + 1, dp);

            ans = open || close || empty;
        }

        return dp[idx][balance] = ans;
    }

    public boolean checkValidString(String s) {
        Boolean[][] dp = new Boolean[s.length()][s.length() + 1];

        return helper(s, 0, 0, dp);
    }
}