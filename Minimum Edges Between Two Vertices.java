class Solution {
    int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {

        int V = adj.size();

        if (u == v) return 0;

        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        q.add(u);
        visited[u] = true;

        int distance = 0;

        while (!q.isEmpty()) {
            int size = q.size();
            distance++;

            for (int i = 0; i < size; i++) {
                int node = q.poll();

                for (int neighbor : adj.get(node)) {
                    if (!visited[neighbor]) {

                        if (neighbor == v) {
                            return distance;
                        }

                        visited[neighbor] = true;
                        q.add(neighbor);
                    }
                }
            }
        }

        return -1;
    }
}
