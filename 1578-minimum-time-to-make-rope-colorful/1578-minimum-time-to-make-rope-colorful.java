class Solution {
    public int minCost(String colors, int[] neededTime) {
        int totalTime = 0;
        int n = colors.length();

        int i = 0; 

        while(i <n){
            int j = i+1;

            int temp = neededTime[i];
            while(j<n && colors.charAt(i) == colors.charAt(j)){
                totalTime += Math.min(neededTime[j], temp);
                temp = Math.max(neededTime[j], temp);
                j++;
            }
            i=j;
        }
        return totalTime;
    }
}