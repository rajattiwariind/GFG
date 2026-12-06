class Solution {

    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            ans.add(new ArrayList<>());
        }

        for (int i = 0; i < V; i++) {

            boolean[] visited = new boolean[V];

            dfs(i, adj, visited);

            for (int j = 0; j < V; j++) {

                if (j != i && visited[j]) {
                    ans.get(j).add(i);
                }
            }
        }

        return ans;
    }

    private void dfs(int node,
                     ArrayList<ArrayList<Integer>> adj,
                     boolean[] visited) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {

            if (!visited[neighbor]) {
                dfs(neighbor, adj, visited);
            }
        }
    }
}
