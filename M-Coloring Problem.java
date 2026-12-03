class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        // code here
        int[] colors = new int[adj.size()];
               return solve(0, colors, m, adj);
           }

           private boolean solve(int node, int[] colors, int m, ArrayList<ArrayList<Integer>> adj) {
               if (node == adj.size()) {
                   return true;
               }

               for (int c = 1; c <= m; c++) {
                   if (isSafe(node, c, colors, adj)) {
                       colors[node] = c;
                       if (solve(node + 1, colors, m, adj)) {
                           return true;
                       }
                       colors[node] = 0;
                   }
               }
               return false;
           }

           private boolean isSafe(int node, int color, int[] colors, ArrayList<ArrayList<Integer>> adj) {
               for (int neighbor : adj.get(node)) {
                   if (colors[neighbor] == color) {
                       return false;
                   }
               }
               return true;
    }
}

