class Solution {
    public String largestNumber(int[] nums) {
        int n = nums.length;
        Integer[] arr = new Integer[n];
        for(int i=0; i<n; i++){
            arr[i] = nums[i];
        }

        Arrays.sort(arr, (a, b) -> {
            String s1 = String.valueOf(a);
            String s2 = String.valueOf(b);

            return (s2+s1).compareTo(s1 + s2);
        });

         // Edge case: all numbers are 0
        if (arr[0] == 0) {
            return "0";
        }

         StringBuilder result = new StringBuilder();

        for (int num : arr) {
            result.append(num);
        }

        return result.toString();
    }
}