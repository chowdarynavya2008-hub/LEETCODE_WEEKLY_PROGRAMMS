class Solution {
    private int maxOr = 0;
    private int count = 0;

    public int countMaxOrSubsets(int[] nums) {
        // The maximum possible bitwise OR is the OR of the entire array
        for (int num : nums) {
            maxOr |= num;
        }
        
        backtrack(nums, 0, 0);
        return count;
    }

    private void backtrack(int[] nums, int index, int currentOr) {
        // Pruning: if we already reached maxOr, all remaining elements can either
        // be included or excluded (2^(remaining) subsets) without changing the OR.
        if (currentOr == maxOr) {
            count += 1 << (nums.length - index);
            return;
        }
        
        if (index == nums.length) {
            return;
        }

        // Choice 1: Include nums[index]
        backtrack(nums, index + 1, currentOr | nums[index]);
        
        // Choice 2: Exclude nums[index]
        backtrack(nums, index + 1, currentOr);
    }
}