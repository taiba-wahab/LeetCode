class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int l = 0;
        int r = 0;
        double maxAvg = Double.NEGATIVE_INFINITY;
        int sum = 0;
        while(r < nums.length) {
            if((r - l + 1) <= k) {
                while((r - l + 1) <= k) {
                    sum += nums[r];
                    r++;
                }
            }
            if((r - l + 1) > k) {
                maxAvg = maxAvg > ((double) sum / k) ? maxAvg : ((double) sum / k);
                sum -= nums[l];
                l++;
            }
        }
        return maxAvg;
    }
}