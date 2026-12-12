class Solution {
    public ArrayList<Integer> minHeightRoot(
        ArrayList<ArrayList<Integer>> adj) {

        int v = adj.size();

        ArrayList<Integer> result = new ArrayList<>();

        if (v == 1) {
            result.add(0);
            return result;
        }

        int[] degree = new int[v];
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < v; i++) {
            degree[i] = adj.get(i).size();

            if (degree[i] == 1) {
                queue.offer(i);
            }
        }

        int remaining = v;

        while (remaining > 2) {
            int size = queue.size();
            remaining -= size;

            for (int i = 0; i < size; i++) {
                int node = queue.poll();

                for (int neighbour : adj.get(node)) {
                    degree[neighbour]--;

                    if (degree[neighbour] == 1) {
                        queue.offer(neighbour);
                    }
                }
            }
        }

        while (!queue.isEmpty()) {
            result.add(queue.poll());
        }

        return result;
    }
}