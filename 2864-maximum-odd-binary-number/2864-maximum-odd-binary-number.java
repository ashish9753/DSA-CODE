class Solution {
    public String maximumOddBinaryNumber(String s) {
        int count = 0;

        for(char c: s.toCharArray()){
            if(c == '1') count++;
        }

        String result = "";

        for(int i = 0; i<s.length()-1; i++){
            if(count > 1) {
                result += "1";
                count--;
            }
            else result += "0";
        }

        return result += "1";

    }
}