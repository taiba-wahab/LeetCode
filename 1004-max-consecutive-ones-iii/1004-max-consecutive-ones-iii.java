class Solution {
    public int longestOnes(int[] nums, int k) {
        int l = 0, r = 0, flips = 0;
        int ans = Integer.MIN_VALUE;
        while(r < nums.length) {
            if(nums[r] == 0) {
                flips++;
            }
            while(flips > k) {
                if(nums[l] == 0) flips--;
                l++;
            }
            ans = Math.max(ans, r - l + 1);
            r++;
        }
        return ans;
    }
}