class Solution {
  public int countSubarrays(int[] arr, int l, int r) {
    // code here

    int n = arr.length;
    Stack<Integer> st = new Stack<>();
    int[] nextGreater =
        new int[n]; // store the index of the next greater element
    for (int i = n - 1; i >= 0; i--) {
      while (!st.isEmpty() && arr[st.peek()] <= arr[i]) {
        st.pop();
      }
      nextGreater[i] = st.isEmpty() ? n : st.peek();
      st.push(i);
    }

    st.clear();
    int[] prevGreaterOrEqual =
        new int[n]; // store the index of the previous greater or equal element
    for (int i = 0; i < n; i++) {
      while (!st.isEmpty() && arr[st.peek()] < arr[i]) {
        st.pop();
      }
      prevGreaterOrEqual[i] = st.isEmpty() ? -1 : st.peek();
      st.push(i);
    }

    int cnt = 0;
    for (int i = 0; i < n; i++) {
      if (arr[i] >= l && arr[i] <= r) {
        cnt += (nextGreater[i] - i) * (i - prevGreaterOrEqual[i]);
      }
    }
    return cnt;
  }
}
