class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five = 0;
        int ten = 0;
        int twenty = 0;
        for(int i = 0; i<bills.length; i++){
            //for 5$
            if(bills[i] == 5) five++;

            //for 10$
            else if(bills[i] == 10){
                if(five > 0){
                    five--;
                    ten++;
                }
                else return false;
            }

            //for 20$
            else{
                if(ten > 0 && five > 0){
                    ten--;
                    five--;
                    twenty++;
                }
                else if(five >= 3){
                    five -= 3;
                    twenty++;
                }
                else return false;
            }
        }
        return true;
    }
}