class Solution {
    public String countAndSay(int n) {
        String s = "1";

        while(n > 1){
            int count = 0;
            String temp = "";
            char curr = s.charAt(0);

            for(char ch: s.toCharArray()){
                if(ch == curr){
                    count++;
                }
                else{
                    temp += count;
                    temp += curr;
                    count = 1;
                    curr = ch;
                }
            }
            temp += count;
            temp += curr;


            s = temp;

            n--;
        }

        return s;
    }
}