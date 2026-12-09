import java.util.*;
import java.io.*;

class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int src = 0; src < n; src++) {
            int[] dist = new int[n];
            int[] parent = new int[n];
            Arrays.fill(dist, Integer.MAX_VALUE / 2);
            Arrays.fill(parent, -1);
            dist[src] = 0;

            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
            pq.offer(new int[]{0, src});

            while (!pq.isEmpty()) {
                int[] top = pq.poll();
                int d = top[0];
                int u = top[1];

                for (ArrayList<Integer> edge : adj.get(u)) {
                    int v = edge.get(0);
                    int w = edge.get(1);

                    if (dist[u] + w < dist[v]) {
                        dist[v] = dist[u] + w;
                        parent[v] = u;
                        pq.offer(new int[]{dist[v], v});
                    } else if (parent[u] != v && parent[v] != u && parent[v] != -1) {
                        ans = Math.min(ans, dist[u] + dist[v] + w);
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}