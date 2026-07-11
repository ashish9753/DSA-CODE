class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxFruit = 0;
        int left = 0;
        for(int right = 0; right < fruits.length; right++){
            map.put(fruits[right], right);

            if(map.size() > 2){
                int minIdx = Collections.min(map.values());
                map.remove(fruits[minIdx]);
                left = minIdx+1;
            }
            maxFruit = Math.max(maxFruit, (right - left) + 1);
        }
        return maxFruit;
    }
}