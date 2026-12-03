import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        // Optional sort enables early pruning when remaining target < candidate
        Arrays.sort(candidates);
        backtrack(candidates, 0, target, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int start, int remaining,
                           List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            int val = candidates[i];
            if (val > remaining) {
                // Since candidates is sorted, no later candidate can fit
                break;
            }

            current.add(val);
            // Pass 'i' (not 'i + 1') because the same number can be reused
            backtrack(candidates, i, remaining - val, current, result);
            current.remove(current.size() - 1);
        }
    }
}