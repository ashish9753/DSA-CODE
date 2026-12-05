class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for(char c: s.toCharArray()){
            if(sb.length() == 0){
                sb.append(c);
            }
            else{
                int n = sb.length();
                int last = sb.charAt(n-1) - 'a';
                int curr = c - 'a';

                int diff = Math.abs(last - curr);


                if(diff == 1 || diff == 25){
                    sb.deleteCharAt(n-1);
                }
                else{
                    sb.append(c);
                }
            }
        }


        return sb.toString();
    }
}