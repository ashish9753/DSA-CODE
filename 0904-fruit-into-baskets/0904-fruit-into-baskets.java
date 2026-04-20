class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int i = 0, j = 0;
        int count = 0; //total result

        while(j < fruits.length){
            map.put(fruits[j], map.getOrDefault(fruits[j], 0)+1);
            
            // shrink window if more than 2 types
            while (map.size() > 2) {
                map.put(fruits[i], map.get(fruits[i]) - 1);

                if (map.get(fruits[i]) == 0) {
                    map.remove(fruits[i]);
                }
                i++;
            }
            // update result
            count = Math.max(count, j - i + 1);
            j++;

        }
        return count;
    }
}