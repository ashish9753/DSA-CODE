class Solution {
    public boolean isSubsequence(String s, String t) {
        if(t.length() < s.length()) return false;

        int i = 0, j = 0;

        while(j < t.length()){
            if(i >= s.length()) return true;

            if(s.charAt(i) == t.charAt(j)){
                i++;
                j++;
            }
            else{
                j++;
            }
        }

        if(i >= s.length()) return true;

        return false;
    }
}