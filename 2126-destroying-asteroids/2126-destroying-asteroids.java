class Solution {
    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        Arrays.sort(asteroids);
        for(int as: asteroids ){
            if(mass >= as){
                mass = mass + as >= 0 ? mass + as : Integer.MAX_VALUE;
            }
            else{
                return false;
            }
        }
        return true;
    }
}