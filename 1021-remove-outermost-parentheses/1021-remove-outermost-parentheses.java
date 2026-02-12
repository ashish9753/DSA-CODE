class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder result = new StringBuilder();
        int d = 0;
        for(char c : s.toCharArray()){
            if(c == '('){
                if(d > 0) result.append(c);
                d++;
            }
            else{
                d--;
                if(d > 0) result.append(c);
            }
        }
        return result.toString();
    }
}