import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign unique groups to items with group = -1
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Create group and item graphs
        List<Integer>[] groupGraph = new ArrayList[m];
        List<Integer>[] itemGraph = new ArrayList[n];

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Store items belonging to each group
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        // Build dependency graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {
                    itemGraph[prev].add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort of groups
        List<Integer> sortedGroups = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            if (groupIndegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            sortedGroups.add(curr);

            for (int next : groupGraph[curr]) {
                groupIndegree[next]--;

                if (groupIndegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Topological sort of items within each group
        List<Integer> result = new ArrayList<>();

        for (int g : sortedGroups) {

            List<Integer> items = groupItems.get(g);

            Queue<Integer> itemQueue = new LinkedList<>();

            for (int item : items) {
                if (itemIndegree[item] == 0) {
                    itemQueue.offer(item);
                }
            }

            int count = 0;

            while (!itemQueue.isEmpty()) {
                int curr = itemQueue.poll();

                result.add(curr);
                count++;

                for (int next : itemGraph[curr]) {
                    itemIndegree[next]--;

                    if (itemIndegree[next] == 0) {
                        itemQueue.offer(next);
                    }
                }
            }

            if (count != items.size()) {
                return new int[0];
            }
        }

        // Convert result to array
        int[] answer = new int[n];

        for (int i = 0; i < n; i++) {
            answer[i] = result.get(i);
        }

        return answer;
    }
}