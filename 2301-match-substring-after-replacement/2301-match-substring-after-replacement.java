
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();

        if (m > n) return false;

        boolean[][] can = new boolean[128][128];

        // A character can always match itself
        for (int i = 0; i < 128; i++) {
            can[i][i] = true;
        }

        // Add allowed replacements
        for (char[] mapping : mappings) {
            can[mapping[0]][mapping[1]] = true;
        }

        // Bit masks for every possible character
        int words = (m + 63) / 64;
        long[][] mask = new long[128][words];

        for (int i = 0; i < m; i++) {
            char patternChar = sub.charAt(i);
            int word = i / 64;
            int bit = i % 64;

            for (int c = 0; c < 128; c++) {
                if (can[patternChar][c]) {
                    mask[c][word] |= (1L << bit);
                }
            }
        }

        // Bit-parallel substring matching
        long[] dp = new long[words];

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            long carry = 1L;

            for (int j = 0; j < words; j++) {
                long nextCarry = dp[j] >>> 63;

                dp[j] = ((dp[j] << 1) | carry) & mask[c][j];

                carry = nextCarry;
            }

            int targetWord = (m - 1) / 64;
            int targetBit = (m - 1) % 64;

            if ((dp[targetWord] & (1L << targetBit)) != 0) {
                return true;
            }
        }

        return false;
    }
}
