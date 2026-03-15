class Solution {
    public double myPow(double x, int n) {
        long exp = n;
        double result = 1.0;

        //for negative
        if(exp < 0){
            x = 1/x;
            exp = -exp;
        }

        while(exp > 0){
            if((exp & 1) == 1){
                result *= x;
            }

            x *= x;
            exp = exp>>1;
        }
        return result;
    }
}