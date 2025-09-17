class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int i = 0, j = 0;
        int prev = Integer.MIN_VALUE;
        List<Integer> list = new ArrayList<>();
        while(i < nums1.length && j < nums2.length){
        if(nums1[i] == nums2[j] && nums1[i] != prev){
                list.add(nums1[i]);
                prev = nums1[i];
                i++;
                j++;    
            }
            else if(nums1[i] < nums2[j]) i++;
            else j++;
        }
        int[] arr = new int[list.size()];
        for (int k = 0; k < list.size(); k++) {
            arr[k] = list.get(k);
        }
        return arr;
    }
}