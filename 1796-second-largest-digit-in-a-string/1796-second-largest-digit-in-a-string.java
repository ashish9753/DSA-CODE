class Solution {
    public int secondHighest(String s) {
        int secLargest = -1;
        int largest = -1;

        for(int i = 0; i<s.length(); i++){
            char c = s.charAt(i);

            if(Character.isDigit(c) && (c-'0') > largest){
                secLargest = largest;
                largest = c - '0';
            }

            else if(Character.isDigit(c) && (c - '0') < largest && (c- '0') > secLargest){
                secLargest = c - '0';
            }
        }

        return secLargest;
    }
}