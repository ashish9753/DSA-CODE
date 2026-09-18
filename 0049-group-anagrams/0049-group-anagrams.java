class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for(String word: strs){
            char[] currWord = word.toCharArray();
            Arrays.sort(currWord);

            String key = new String(currWord);

            if(!map.containsKey(key)){
                map.put(key, new ArrayList<>());
            }

            map.get(key).add(word);

        }

        return new ArrayList<>(map.values());
    }
}