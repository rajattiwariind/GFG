class Solution {

  public int[] bitonicArray(int n, int l, int r) {

    int[] ans = new int[n];

    int max_ele = 2 * (r - l) + 1;

    if (n > max_ele) {

      return new int[] {-1};
    }

    int cnt = r - l + 1;

    int right_ele = cnt - 1;

    int left_ele = 2;

    for (int i = 2; i <= cnt; i++) {

      left_ele = i;

      if (left_ele + right_ele >= n) {

        break;
      }
    }

    int idx = 0;

    for (int i = r - left_ele + 1; i <= r; i++) {

      ans[idx++] = i;

      n--;
    }

    int i = r - 1;

    while (n > 0) {

      ans[idx++] = i;

      i--;

      n--;
    }

    return ans;
  }
}
