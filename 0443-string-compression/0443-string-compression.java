
class Solution {
    public int compress(char[] chars) {
        if (chars.length == 0) return 0;

        int i = 0;
        char curr = chars[i];
        int count = 0;
        int j = 0;

        while (i < chars.length) {
            if (chars[i] == curr) {
                count++;
                i++;
            } else {
                chars[j++] = curr;

                if (count > 1) {
                    for (char c : String.valueOf(count).toCharArray()) {
                        chars[j++] = c;
                    }
                }

                curr = chars[i];
                count = 0;
            }
        }

        chars[j++] = curr;

        if (count > 1) {
            for (char c : String.valueOf(count).toCharArray()) {
                chars[j++] = c;
            }
        }

        return j;
    }
}
