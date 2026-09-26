class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int ws = 0;
        int s = 0;
        for (int i = 0; i < k; i++) {
            ws += nums[i];
        }
        s = ws;
        for (int i = k; i < nums.length; i++) {
            ws += nums[i] - nums[i - k];
            s = Math.max(ws, s);
        }
        return (double) s / k;

    }
}