class Solution {
    public int secondHighest(String s) {
        int secLargest = -1;
        int largest = -1;

        for(char c: s.toCharArray()){
            
            if(c >= '0' && c <= '9'){
                int digit = c - '0';


                if(digit > largest){
                    secLargest = largest;
                    largest = digit;
                }

                else if(digit < largest && digit > secLargest){
                    secLargest = digit;
                }
            }
        }

        return secLargest;
    }
}