class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, ArrayList<String>> map = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {

            char[] ch = strs[i].toCharArray();
            Arrays.sort(ch);

            String temp = new String(ch);

            map.putIfAbsent(temp, new ArrayList<>());
            map.get(temp).add(strs[i]);
        }

        List<List<String>> result = new ArrayList<>();

        for (Map.Entry<String, ArrayList<String>> entry : map.entrySet()) {
            result.add(entry.getValue());
        }

        return result;
    }
}