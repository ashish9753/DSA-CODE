class Solution {
    public boolean wordPattern(String pattern, String s) {
        HashMap<Character, String> map = new HashMap<>();
        HashMap<String, Character> reverse = new HashMap<>();

        String[] arr = s.split(" ");
        if (pattern.length() != arr.length) return false;

        for (int i = 0; i < arr.length; i++) {
            char curr = pattern.charAt(i);
            String word = arr[i];

            if (map.containsKey(curr) && !map.get(curr).equals(word))
                return false;

            if (reverse.containsKey(word) && reverse.get(word) != curr)
                return false;

            map.put(curr, word);
            reverse.put(word, curr);
        }

        return true;
    }
}