class Solution {
    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public void moveZeroes(int[] nums) {
        int j = 0;
        int i = 0;
        if(nums.length == 1) return;
        while(i < nums.length && j < nums.length) {
            if(nums[j] == 0) {
                while(j < nums.length && nums[j] == 0) {
                    j++;
                }
            }
            else {
                i++;
                j++;
            }
            if(j < nums.length && nums[j] != 0 && nums[i] == 0) {
                swap(nums, i ,j);
                i++;
                // j++;
            }
        }
    }
}