class Solution {
    public String destCity(List<List<String>> paths) {
        String dest = paths.get(0).get(0);

        HashMap<String, String> map = new HashMap<>();
        HashSet<String> set = new HashSet<>();

        for(int i = 0; i<paths.size(); i++){
            map.put(paths.get(i).get(0), paths.get(i).get(1));
        }

        for(int i = 0; i<paths.size(); i++){
            if(!set.contains(dest)){
                set.add(dest);
                if(map.get(dest) != null){
                    dest = map.get(dest);
                }
            }
            else{
                break;
            }
        }

        return dest;
    }
}