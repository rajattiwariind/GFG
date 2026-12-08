import java.util.*;

class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        
        pq.offer(new int[]{0, 0}); // {weight, vertex}
        int mstSum = 0;
        
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int wt = curr[0];
            int u = curr[1];
            
            if (visited[u]) continue;
            
            visited[u] = true;
            mstSum += wt;
            
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);
                if (!visited[v]) {
                    pq.offer(new int[]{w, v});
                }
            }
        }
        
        return mstSum;
    }
}