class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        boolean[] visited = new boolean[n];
        int[] visitId = new int[n];
        int[] depth = new int[n];

        int ans = -1;

        for (int i = 0; i < n; i++) {

            if (visited[i]) {
                continue;
            }

            int node = i;
            int steps = 0;

            // Traverse the current path
            while (node != -1 && !visited[node]) {

                visited[node] = true;
                visitId[node] = i + 1;
                depth[node] = steps;

                steps++;

                // Get the next node
                if (adj.get(node).isEmpty()) {
                    node = -1;
                } else {
                    node = adj.get(node).get(0);
                }
            }

            // Check whether a cycle exists in this traversal
            if (node != -1 && visitId[node] == i + 1) {

                int cycleLength = steps - depth[node];

                ans = Math.max(ans, cycleLength);
            }
        }

        return ans;
    }
}

