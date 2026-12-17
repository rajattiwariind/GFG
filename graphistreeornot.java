class Solution {
    public boolean isTree(int V, int[][] edges) {
        // Property check: A tree with V vertices MUST have exactly V - 1 edges.
        // If there are fewer, the graph is disconnected. If more, there is a cycle.
        if (edges.length != V - 1) return false;

        // 'set' keeps track of all visited nodes to detect cycles and verify connectivity.
        Set<Integer> set = new HashSet<>();
        
        // Queue stores pairs of {currentNode, parentNode}.
        // Tracking the parent prevents us from falsely flagging the undirected edge 
        // we just traveled along as a cycle.
        Queue<int[]> q = new LinkedList<>();
        
        // Build the adjacency list representation of the undirected graph.
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }
        
        // Populate the adjacency list (add edges in both directions since it's undirected).
        for (int[] e : edges) {
            graph.get(e[0]).add(e[1]);
            graph.get(e[1]).add(e[0]);
        }

        // Start BFS traversal from node 0. Since it's the root, its parent is -1.
        q.offer(new int[] {0, -1});
        set.add(0);

        while (!q.isEmpty()) {
            int[] top = q.poll();
            int currentNode = top[0];
            int parentNode = top[1];

            // Explore all neighbors (children) of the current node.
            for (int child : graph.get(currentNode)) {
                // Skip the node we just came from (avoid backtracking on the same edge).
                if (child == parentNode) continue;

                // If the neighbor has already been visited, we found a cycle!
                if (set.contains(child)) return false;

                // Mark the neighbor as visited and add it to the queue with currentNode as its parent.
                set.add(child);
                q.offer(new int[] {child, currentNode});
            }
        }

        // Connectivity check: If the total number of visited nodes equals V,
        // the entire graph is connected (and since we found no cycles, it's a valid tree).
        // (Note: You can simplify this line to just `return set.size() == V;`)
        return set.size() == V ? true : false;
    }
}