class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();

        for(String s: arr){
            map.put(s, map.getOrDefault(s, 0)+1);
        }

        for(String s: arr){
            int val = map.get(s);
            if(val == 1){
                if(k == 1) return s;
                else k--;
            }
        }
        return "";
    }
}