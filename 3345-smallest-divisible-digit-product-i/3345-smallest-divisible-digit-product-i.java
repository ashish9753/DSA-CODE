class Solution {
    public boolean helper(int temp, int t){
        int digitproduct = 1;
        while(temp != 0){
            digitproduct *= temp%10;
            temp /= 10;
        }
        return (digitproduct % t == 0);
    }
    public int smallestNumber(int n, int t) {

        for(int i= n; i<Integer.MAX_VALUE; i++){
            if(helper(i, t)) return i;
        }
        return -1;
    }
}