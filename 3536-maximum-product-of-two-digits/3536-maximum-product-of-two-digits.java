class Solution {
    public int maxProduct(int n) {
        int firstMax = 0;
        int secMax = 0;
        
        while(n > 0){
            int last = n%10;
            if(last >= firstMax){
                secMax = firstMax;
                firstMax = last;
            }
            else if(last < firstMax && last > secMax){
                secMax = last;
            }
            n /= 10;
        }
        return firstMax * secMax;
    }
}