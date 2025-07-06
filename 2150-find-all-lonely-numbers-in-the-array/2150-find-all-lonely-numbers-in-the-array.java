class Solution {
    public List<Integer> findLonely(int[] nums) {
        HashMap<Integer , Integer> map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for(int elements: nums){
            map.put(elements, map.getOrDefault(elements, 0)+1);
        }

        for(int ele : nums){
            if(map.get(ele)>1 ||map.containsKey(ele +1) || map.containsKey(ele -1)){
                continue;
            }
            list.add(ele);   
        }
        return list;
    }
}