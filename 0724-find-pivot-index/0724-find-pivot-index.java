class Solution {
    public int pivotIndex(int[] nums) {
        int totalSum = 0;
        int leftSum = 0;
        int rightSum = 0;
        for(int i = 0; i < nums.length; i++) {
            totalSum += nums[i];
        }
        for(int i = 0; i < nums.length; i++) {
            leftSum += (i > 0) ? nums[i - 1] : 0;
            rightSum = totalSum - leftSum - nums[i];
            if(rightSum == leftSum) return i;
        }
        return -1;
    }
}