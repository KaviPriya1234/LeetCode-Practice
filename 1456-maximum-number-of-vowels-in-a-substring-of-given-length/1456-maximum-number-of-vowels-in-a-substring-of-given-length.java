class Solution {
    public int maxVowels(String s, int k) {
        int count = 0, max = 0;
        for (int i = 0; i < s.length(); i++) {
            if ("aeiou".contains(s.charAt(i) + ""))
                count++;
            if (i >= k && "aeiou".contains(s.charAt(i-k) + ""))
                count--;
            max = Math.max(max, count);
        }
        return max;
    }
}

