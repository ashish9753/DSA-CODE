class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        List<int[]> result = new ArrayList<>();

        int i = 0;
        int j = 0;

        while(i < nums1.length  && j < nums2.length){
            if(nums1[i][0] == nums2[j][0]){
                int[] arr = new int[2];
                arr[0] = nums1[i][0];
                arr[1] = nums1[i][1] + nums2[j][1];
                result.add(arr);
                i++;
                j++;
            }
            else{
                if(nums1[i][0] < nums2[j][0]){
                    result.add(nums1[i]);
                    i++;
                }
                else{
                    result.add(nums2[j]);
                    j++;
                }
            }
        }

        while(i < nums1.length){
            result.add(nums1[i]);
            i++;
        }
        while(j < nums2.length){
            result.add(nums2[j]);
            j++;
        }

        return result.toArray(new int[result.size()][]);
    }
}