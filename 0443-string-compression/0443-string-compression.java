
class Solution {
    public int compress(char[] chars) {
        int k = 0;

        for (int i = 0; i < chars.length; i++) {
            int count = 1;

            while (i + 1 < chars.length && chars[i] == chars[i + 1]) {
                count++;
                i++;
            }

            chars[k++] = chars[i];

            if (count > 1) {
                String s = String.valueOf(count);
                for (char c : s.toCharArray()) {
                    chars[k++] = c;
                }
            }
        }
        return k;
    }
}
