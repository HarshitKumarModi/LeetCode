
class Solution {
    int[] parent;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            // Already friends: request is successful
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean allowed = true;

            // Check all restrictions
            for (int[] restriction : restrictions) {
                int x = find(restriction[0]);
                int y = find(restriction[1]);

                if ((x == rootU && y == rootV) ||
                    (x == rootV && y == rootU)) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                parent[rootU] = rootV;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}
