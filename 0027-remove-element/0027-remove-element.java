class Solution {
    public int removeElement(int[] nums, int val) {
        int n=nums.length;
        int slow=0,fast=0;
        for(;fast<n;fast++) {
            if(nums[fast] !=val) {
                nums[slow]=nums[fast];
                slow++;
            }
        }
        return slow;
    }
}