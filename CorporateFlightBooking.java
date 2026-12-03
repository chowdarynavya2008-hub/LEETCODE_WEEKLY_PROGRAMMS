class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        // Difference array of size n to record range deltas in O(1)
        int[] diff = new int[n];

        for (int[] booking : bookings) {
            int first = booking[0];
            int last = booking[1];
            int seats = booking[2];

            // Flights are 1-indexed, so convert to 0-indexed
            diff[first - 1] += seats;
            if (last < n) {
                diff[last] -= seats;
            }
        }

        // Prefix sum over the difference array reconstructs total seats per flight
        for (int i = 1; i < n; i++) {
            diff[i] += diff[i - 1];
        }

        return diff;
    }
}