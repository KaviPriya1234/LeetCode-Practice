class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        char a[] = s.toCharArray();
        char b[] = t.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        int left = 0;
        int right = a.length - 1;

        while (left <= right) {
            if (a[left] != b[left] || a[right] != b[right]) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}