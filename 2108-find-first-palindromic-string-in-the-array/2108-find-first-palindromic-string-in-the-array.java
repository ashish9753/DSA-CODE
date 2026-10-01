class Solution {
    public boolean ispal(String s){
        int lo = 0;
        int hi = s.length()-1;

        while(lo <= hi){
            if(s.charAt(lo) != s.charAt(hi)) return false;
            lo++;
            hi--;
        }
        return true;
    }
    public String firstPalindrome(String[] words) {

        for(String word : words){
            if(word.charAt(0) != word.charAt(word.length()-1)) continue;
            else{
                if(ispal(word)) return word;
            }
        }
        return "";
    }
}