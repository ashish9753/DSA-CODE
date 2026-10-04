class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int count = 0;

        for(int i = 0; i<flowerbed.length; i++){
            int left = i == 0 ? 0 : flowerbed[i-1];
            int right = i == flowerbed.length-1 ? 0: flowerbed[i+1];

            if(flowerbed[i] == 0 && left == 0 && right == 0){
                count++;
                flowerbed[i] = 1;
            }
        }

        for(int i: flowerbed){
            System.out.print(i + " ");
        }

        return count >= n;
    }
}