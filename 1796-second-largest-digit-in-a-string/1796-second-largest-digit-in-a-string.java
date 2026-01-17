class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = largest;
        for(int i = 0; i<s.length(); i++){
            if(Character.isDigit(s.charAt(i))){
                int num = s.charAt(i) - '0';
                if(num > largest){
                    secondLargest = largest;
                    largest = num;
                }
                else if(num < largest && num > secondLargest){
                    secondLargest = num;
                }
            }
        }
        return secondLargest;
    }
}