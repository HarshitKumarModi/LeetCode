
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(freq);

        int deletions = 0;
        int remove = distinct - k;

        for (int f : freq) {
            if (f > 0 && remove > 0) {
                deletions += f;
                remove--;
            }
        }

        return deletions;
    }
}
