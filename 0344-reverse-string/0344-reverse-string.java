class Solution {
    public void reverse(char[] s, int lo, int hi){
        if(lo >= hi) return;
        char temp = s[lo];
        s[lo] = s[hi];
        s[hi] = temp;
        reverse(s, lo+1, hi-1);
    }
    public void reverseString(char[] s) {
        reverse(s, 0, s.length-1);
    }
}