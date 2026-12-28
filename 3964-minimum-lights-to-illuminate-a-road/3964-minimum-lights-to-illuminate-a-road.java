class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark the coverage of all existing bulbs.
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = (int) Math.max(0L, (long) i - v);
                int right = (int) Math.min((long) n - 1, (long) i + v);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Calculate initially visible positions.
        boolean[] visible = new boolean[n];
        int coverage = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];
            visible[i] = coverage > 0;
        }

        // Greedily install additional bulbs.
        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (!visible[i]) {
                ans++;

                // Place the bulb as far right as possible.
                int pos = Math.min(n - 1, i + 1);

                int left = Math.max(0, pos - 1);
                int right = Math.min(n - 1, pos + 1);

                // Mark positions illuminated by the new bulb.
                for (int j = left; j <= right; j++) {
                    visible[j] = true;
                }
            }
        }

        return ans;
    }
}