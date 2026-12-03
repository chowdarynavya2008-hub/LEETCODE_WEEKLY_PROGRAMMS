class Solution {
    public int[] runningSum(int[] nums) {
        // Each index i (from 1 to n-1) accumulates the previous running sum
        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1];
        }
        return nums;
    }
}