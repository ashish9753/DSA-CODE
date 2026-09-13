class Solution {
    public int numberOfSubstrings(String s) {
        int a = 0;
        int b = 0;
        int c = 0;

        if(s.length() < 3) return 0;

        int left = 0;
        int n = s.length();
        int result = 0;
        
        for(int right = 0; right < n; right ++){
            if(s.charAt(right) == 'a') a++;
            else if(s.charAt(right) == 'b') b++;
            else c++;

            while (a > 0 && b > 0 && c > 0){
                result += n - right;
                
                if(s.charAt(left) == 'a') a--;
                else if(s.charAt(left) == 'b') b--;
                else c--;

                left++;
            }
        }
        return result;
    }
}