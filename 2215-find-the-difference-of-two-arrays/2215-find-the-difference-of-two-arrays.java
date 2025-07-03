class Solution {
    List<Integer> diffnumber(int[] num1, int[] num2){
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set = new HashSet<>();
        for(int num : num1){
            set.add(num);
        }
        for(int num : num2){
            if(!set.contains(num)){
                set1.add(num);
            }
        }
        List<Integer> list = new ArrayList<>(set1);
        return list;
    }
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List <Integer>>  list = new ArrayList<>();
        list.add(diffnumber(nums2, nums1));
        list.add(diffnumber(nums1, nums2));
        return list;
    }
}