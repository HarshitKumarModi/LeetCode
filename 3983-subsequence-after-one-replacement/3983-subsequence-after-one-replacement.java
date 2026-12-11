
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        left[0] = -1;
        int j = 0;

        // Find earliest positions for prefixes
        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                left[i + 1] = m;
            } else {
                left[i + 1] = j;
                j++;
            }
        }

        right[n] = m;
        j = m - 1;

        // Find latest positions for suffixes
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) {
                right[i] = -1;
            } else {
                right[i] = j;
                j--;
            }
        }

        // Check whether one character can be replaced
        for (int i = 0; i < n; i++) {
            if (left[i] + 1 < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
