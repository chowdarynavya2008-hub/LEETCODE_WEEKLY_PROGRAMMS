class Solution {
    public int maxProduct(int[] nums) {
        int currentMax = nums[0];
        int currentMin = nums[0];
        int answer = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];

            // A negative number flips a minimum (very negative) product into a maximum
            if (num < 0) {
                int temp = currentMax;
                currentMax = currentMin;
                currentMin = temp;
            }

            // Either start a fresh subarray at num or extend the previous subarray
            currentMax = Math.max(num, currentMax * num);
            currentMin = Math.min(num, currentMin * num);

            answer = Math.max(answer, currentMax);
        }

        return answer;
    }
}