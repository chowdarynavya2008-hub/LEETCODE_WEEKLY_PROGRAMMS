import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int index, List<Integer> current, List<List<Integer>> result) {
        // Base case: we've made a decision for every element
        if (index == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Choice 1: Include nums[index]
        current.add(nums[index]);
        backtrack(nums, index + 1, current, result);

        // Backtrack: undo the inclusion before exploring the exclusion branch
        current.remove(current.size() - 1);

        // Choice 2: Exclude nums[index]
        backtrack(nums, index + 1, current, result);
    }
}