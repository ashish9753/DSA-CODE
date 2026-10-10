class Solution {
    public int compress(char[] chars) {
        if (chars.length == 0) return 0;

        String s = "";

        int i = 0;
        char curr = chars[i];
        int count = 0;

        while(i < chars.length){
            
            if(chars[i] == curr){
                count++;
                i++;
            }
            else{
                s += curr;
                if(count > 1) s += count;
                
                curr = chars[i];
                count = 0;
            }
        }

        s += curr;
        if(count > 1) s += count;

        for (int j = 0; j < s.length(); j++) {
            chars[j] = s.charAt(j);
        }

        return s.length();
    }
}