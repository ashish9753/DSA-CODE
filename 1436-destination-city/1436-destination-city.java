class Solution {
    public String destCity(List<List<String>> paths) {
        HashSet<String> set = new HashSet<>();
        int n = paths.size();

        for(int i= 0; i<n; i++){
            set.add(paths.get(i).get(0));
        }

        for(int i = 0; i<n; i++){
            if(!set.contains(paths.get(i).get(1))){
                return paths.get(i).get(1);
            }
        }

        return "";
    }
}