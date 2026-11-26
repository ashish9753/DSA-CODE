class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        Arrays.sort(potions);
        int n = potions.length;
        
        for(int i = 0; i <spells.length; i++){

            int lo = 0;
            int hi = potions.length-1;
            int ans = n;

            while(lo <= hi){
                int mid = lo + (hi - lo)/2;

                if((long) potions[mid] * spells[i] >= success){
                    ans = mid;
                    hi = mid-1;
                }
                else{
                    lo = mid + 1;
                }
            }

            spells[i] = n - ans;
        }

        return spells;
    }
}