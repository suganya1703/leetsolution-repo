 
class Solution {
    public int minimumAverageDifference(int[] nums) {

        long total = 0;

        for (int i = 0; i < nums.length; i++) {
            total += nums[i];
        }

        long left = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < nums.length; i++) {

            left += nums[i];

            long right = total - left;

            long a = left / (i + 1);

            long b = 0;

            if (i != nums.length - 1) {
                b = right / (nums.length - i - 1);
            }

            long diff = Math.abs(a - b);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
