class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five = 0;
        int ten = 0;
        int twenty = 0;

        for(int i: bills){
            if(i == 5) five++;

            else if(i == 10){
                if(five <= 0) return false;
                else{
                    five--;
                    ten++;
                }
            }
            else{
                if(ten >= 1 && five >= 1){
                    twenty++;
                    five--;
                    ten--;
                }
                else if(five >= 3){
                    twenty++;
                    five -= 3;
                }
                else return false;
            }
        }
        return true;
    }
}