
class Solution {
    public int[][] merge(int[][] intervals) {

        int n = intervals.length;

        // Step 1: Bubble Sort
        for(int i = 0; i < n - 1; i++) {
            for(int j = 0; j < n - 1 - i; j++) {

                if(intervals[j][0] > intervals[j+1][0]) {

                    int[] temp = intervals[j];
                    intervals[j] = intervals[j+1];
                    intervals[j+1] = temp;
                }
            }
        }

        // Step 2: Merge intervals
        int[][] ans = new int[n][2];
        int k = 0;

        for(int i = 0; i < n; i++) {

            if(k == 0 || intervals[i][0] > ans[k-1][1]) {

                ans[k][0] = intervals[i][0];
                ans[k][1] = intervals[i][1];
                k++;
            }
            else {
                ans[k-1][1] = Math.max(ans[k-1][1], intervals[i][1]);
            }
        }

        return java.util.Arrays.copyOf(ans, k);
    }
}
