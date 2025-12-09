class Solution {
    public String largestOddNumber(String num) {
        int last = -1;
        String result = "";
        for(int i = num.length()-1; i >= 0; i--){
            int l = num.charAt(i)-'0';
            if(l % 2 != 0){
                last = i;
                break;
            }
        }
        if(last == -1) return "";
        result = num.substring(0, last+1);
        return result;
    }
}