class Solution {
  public int[] pointCounts(int n, int[][] intervals) {
    // code here
    int m = intervals.length;

    int[] res = new int[n];
    for (int i = 0; i < m; i++) {
      int l = intervals[i][0];
      int r = intervals[i][1];
      int count = intervals[i][2];
        res[l] += count;
        if (r + 1 < n) {
            res[r + 1] -= count;
      }
    }
    
    for (int i = 1; i < n; i++) {
         res[i] += res[i - 1];
       }

    return res;
  }
}
