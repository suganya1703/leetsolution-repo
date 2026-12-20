class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int expecsum=n*(n+1)/2;
        int normalsum=0;
        for(int i=0;i<n;i++) {
            normalsum+=nums[i];

        }
        return expecsum-normalsum;
    }
}