class Solution {
    public int reverseDegree(String s) {
        int[] arr = new int[26];

        for(char ch: s.toCharArray()){
            int idx = ch - 'a';

            arr[idx] = 'z' - ch + 1;

        }


        int result = 0;
    
        for(int i = 0; i<s.length(); i++){

            int idx = s.charAt(i) - 'a' ;

            result += (arr[idx]*(i+1));
        }

        return result;
    }
}