
class Solution {
    boolean checkPath(ArrayList<ArrayList<Integer>> adj, int src, int dest) {
        int V = adj.size();
        boolean[] visited = new boolean[V];

        return dfs(adj, src, dest, visited);
    }

    boolean dfs(ArrayList<ArrayList<Integer>> adj, int node,
                int dest, boolean[] visited) {

        if (node == dest) {
            return true;
        }

        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                if (dfs(adj, neighbor, dest, visited)) {
                    return true;
                }
            }
        }

        return false;
    }
}
