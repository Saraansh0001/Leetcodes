
class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Give ungrouped items unique groups
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Step 3: Build dependencies
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                itemGraph.get(prev).add(i);

                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                }
            }
        }

        // Step 4: Topologically sort groups
        List<Integer> sortedGroups = topoSort(groupGraph, m);

        if (sortedGroups.isEmpty()) {
            return new int[0];
        }

        // Step 5: Topologically sort items
        List<Integer> sortedItems = topoSort(itemGraph, n);

        if (sortedItems.isEmpty()) {
            return new int[0];
        }

        // Step 6: Store sorted items group-wise
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int item : sortedItems) {
            groupItems.get(group[item]).add(item);
        }

        // Step 7: Combine groups in sorted order
        int[] answer = new int[n];
        int index = 0;

        for (int g : sortedGroups) {
            for (int item : groupItems.get(g)) {
                answer[index++] = item;
            }
        }

        return answer;
    }

    public List<Integer> topoSort(List<List<Integer>> graph, int size) {

        int[] indegree = new int[size];

        for (int i = 0; i < size; i++) {
            for (int next : graph.get(i)) {
                indegree[next]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {

            int curr = queue.poll();
            result.add(curr);

            for (int next : graph.get(curr)) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        if (result.size() != size) {
            return new ArrayList<>();
        }

        return result;
    }
}
