class Solution {
    public void helper(String digits, HashMap<Integer, String[]> map, ArrayList<String> result, String temp, int idx){
        if(idx >= digits.length()){
            result.add(temp);
            return;
        }

        int digit = digits.charAt(idx) - '0';

        for(String ch : map.get(digit)){
            helper(digits, map, result, temp + ch, idx+1);
        }
    }

    public List<String> letterCombinations(String digits) {
        HashMap<Integer, String[]> map = new HashMap<>();

        map.put(2, new String[] { "a", "b", "c"});
        map.put(3, new String[] { "d", "e", "f"});
        map.put(4, new String[] { "g", "h", "i"});
        map.put(5, new String[] { "j", "k", "l"});
        map.put(6, new String[] { "m", "n", "o"});
        map.put(7, new String[] { "p", "q", "r", "s"});
        map.put(8, new String[] { "t", "u", "v"});
        map.put(9, new String[] { "w", "x", "y", "z"});

        ArrayList<String> result = new ArrayList<>();

        helper(digits, map, result, "", 0);

        return result;
    }
}