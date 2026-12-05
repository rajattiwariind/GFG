class Solution {

    void dfs1(int node, boolean[] visited,
              ArrayList<ArrayList<Integer>> adj,
              Stack<Integer> stack) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs1(neighbor, visited, adj, stack);
            }
        }

        stack.push(node);
    }

    void dfs2(int node, boolean[] visited,
              ArrayList<ArrayList<Integer>> reverseAdj) {

        visited[node] = true;

        for (int neighbor : reverseAdj.get(node)) {
            if (!visited[neighbor]) {
                dfs2(neighbor, visited, reverseAdj);
            }
        }
    }

    // GFG expects countSCC()
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        // Step 1: First DFS
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs1(i, visited, adj, stack);
            }
        }

        // Step 2: Reverse graph
        ArrayList<ArrayList<Integer>> reverseAdj =
            new ArrayList<>();

        for (int i = 0; i < V; i++) {
            reverseAdj.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {
            for (int neighbor : adj.get(i)) {
                reverseAdj.get(neighbor).add(i);
            }
        }

        // Step 3: Reset visited
        visited = new boolean[V];

        // Step 4: Second DFS and count SCCs
        int count = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();

            if (!visited[node]) {
                dfs2(node, visited, reverseAdj);
                count++;
            }
        }

        return count;
    }
}
