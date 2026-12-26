class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;

        // Store original indices
        Integer[] indices = new Integer[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        // Sort indices based on array values
        Arrays.sort(indices, (a, b) ->
            Integer.compare(arr[a], arr[b])
        );

        int peaks = 0;

        // Count local peaks
        for (int i = 1; i < n - 1; i++) {
            if (indices[i] > indices[i - 1] &&
                indices[i] > indices[i + 1]) {

                peaks++;
            }
        }

        return peaks + 1;
    }
}

