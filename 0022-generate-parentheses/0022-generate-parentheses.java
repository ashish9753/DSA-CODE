class Solution {
    void fun(int o, int c, int n,String s, List<String> temp){
        if (s.length() == 2 * n) {
            temp.add(s); // Add the valid combination
            return;
        }
        if(o <n){
            fun(o+1, c, n , s+"(", temp);
        }
        if(o>c){
            fun(o, c+1,n, s+")", temp);
        }
    }
    public List<String> generateParenthesis(int n) {
        int o = 0;
        int c = 0;
        List<String> temp = new ArrayList<>();
        fun(o, c, n,"", temp);
        return temp;

    }
}