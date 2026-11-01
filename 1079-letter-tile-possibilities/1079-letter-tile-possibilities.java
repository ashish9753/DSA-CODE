class Solution {

    public void helper(String tiles, String temp, boolean[] isUsed, HashSet<String> set){

        set.add(temp);

        for(int i = 0; i<tiles.length(); i++){
            if(isUsed[i] == false){
                isUsed[i] = true;
                helper(tiles, temp + tiles.charAt(i), isUsed, set);
                isUsed[i] = false;
            }
        }
    }

    public int numTilePossibilities(String tiles) {
        HashSet<String> set = new HashSet<>();
        boolean[] isUsed = new boolean[tiles.length()];

        helper(tiles, "", isUsed, set);

        return set.size()-1;
    }
}