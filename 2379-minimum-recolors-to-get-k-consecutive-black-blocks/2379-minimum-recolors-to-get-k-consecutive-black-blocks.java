class Solution {
    public int minimumRecolors(String blocks, int k) {
        int min = Integer.MAX_VALUE;
        int left = 0;

        int whiteCount =  0;


        int right = k-1;

        for(int i = 0; i<= right; i++){
            if(blocks.charAt(i) == 'W') whiteCount++;
        }

        min = whiteCount;

        while(right + 1 < blocks.length()){
            left++;
            right++;

            if(blocks.charAt(left-1) == 'W') whiteCount--;
            if(blocks.charAt(right) == 'W') whiteCount++;
            min = Math.min(min, whiteCount);
            
            
        }
        return min;
    }
}