class Solution {
    public String largestGoodInteger(String num) {
        int largest = -1;
        int count = 0;
        int temp = -1;
        int n = num.length();

        for(char i: num.toCharArray()){

            int curr = i - '0';

            if(temp != curr){
                count = 1;
                temp = curr;
            }  

            else{
                count++;
                if(count == 3 && temp > largest){
                    largest = temp;
                }
            }
        }
        String result = "";
        if(largest != -1){
            for(int i = 0; i<3; i++){
                result += largest;
            }
        }

        return result;
    }
}