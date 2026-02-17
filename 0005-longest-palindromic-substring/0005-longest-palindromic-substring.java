class Solution {
    public String longestPalindrome(String s) {
        if(s.length() <= 1) return s;

        String LPS = "";
        for(int i = 1; i < s.length(); i++){
            int lo = i;
            int hi = i;


            //Odd Length
            while(s.charAt(lo) == s.charAt(hi)){
                lo--;
                hi++;
                if(lo == -1 || hi == s.length()) break;
                
            }
            String palindrom = s.substring(lo+1, hi);
            if(palindrom.length() > LPS.length()){
                LPS = palindrom;
            }


            //even length;
            lo = i-1;
            hi = i;

            while(s.charAt(lo) == s.charAt(hi)){
                lo--;
                hi++;
                if(lo == -1 || hi == s.length()) break;
                
            }
            palindrom = s.substring(lo+1, hi);
            if(palindrom.length() > LPS.length()){
                LPS = palindrom;
            }
        }
        return LPS;
    }
}