
import java.util.*;

class Solution {
    Map<String, Boolean> memo = new HashMap<>();

    public boolean possiblyEquals(String s1, String s2) {
        memo.clear();
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        boolean ans = false;

        // Process digits in s1
        int num = 0;
        for (int k = i; k < s1.length()
                && Character.isDigit(s1.charAt(k)); k++) {
            num = num * 10 + (s1.charAt(k) - '0');

            if (dfs(s1, s2, k + 1, j, diff + num)) {
                ans = true;
                break;
            }
        }

        // Process digits in s2
        num = 0;
        if (!ans) {
            for (int k = j; k < s2.length()
                    && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    ans = true;
                    break;
                }
            }
        }

        // Match letters using available wildcard characters
        if (!ans && diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {
            ans = dfs(s1, s2, i, j + 1, diff - 1);
        }

        if (!ans && diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {
            ans = dfs(s1, s2, i + 1, j, diff + 1);
        }

        // Match equal letters
        if (!ans && diff == 0 && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {
            ans = dfs(s1, s2, i + 1, j + 1, 0);
        }

        memo.put(key, ans);
        return ans;
    }
}
