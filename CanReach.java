class Solution {
    public boolean canReach(int[] arr, int start) {
        // 1. Out-of-bounds check or already visited check
        if (start < 0 || start >= arr.length || arr[start] < 0) {
            return false;
        }
        if (arr[start] == 0) {
            return true;
        }
        int jump = arr[start];
        arr[start] = -arr[start];
        return canReach(arr, start + jump) || canReach(arr, start - jump);
    }
}