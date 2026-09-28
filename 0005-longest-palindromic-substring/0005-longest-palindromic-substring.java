class Solution {
    public String longestPalindrome(String s) {
        if(s.length() <= 1) return s;

        int max = Integer.MIN_VALUE;

        String result = "";

        for(int i = 1; i<s.length(); i++){
            int p1 = i, p2 = i;

            while((p1 >= 0 && p2 < s.length()) && s.charAt(p1) == s.charAt(p2)){
                p1--;
                p2++;
            }
            String temp = s.substring(p1+1, p2);
            if(temp.length() > max){
                result = temp;
                max = temp.length();
            }

            p1 = i-1; p2 = i;
            while((p1 >= 0 && p2 < s.length()) && s.charAt(p1) == s.charAt(p2)){
                p1--;
                p2++;
            }
            temp = s.substring(p1+1, p2);
            if(temp.length() > max){
                result = temp;
                max = temp.length();
            }
        }

        return result;
    }
}