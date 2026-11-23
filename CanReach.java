class Solution {
    public boolean canReach(int[] arr, int start) {
        // 1. Out-of-bounds check or already visited check
        if (start < 0 || start >= arr.length || arr[start] < 0) {
            return false;
        }

        // 2. Target reached
        if (arr[start] == 0) {
            return true;
        }

        // 3. Mark current index as visited by negating its value
        int jump = arr[start];
        arr[start] = -arr[start];

        // 4. Explore both jump directions
        return canReach(arr, start + jump) || canReach(arr, start - jump);
    }
}