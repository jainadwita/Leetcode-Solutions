class Solution {
    public void moveZeroes(int[] nums) {
        int low = 0;
        for (int mid = 0; mid < nums.length; mid++) {
            if (nums[mid] != 0) {
                int temp = nums[mid];
                nums[mid] = nums[low];
                nums[low] = temp;
                low++;
            }
        }
    }
}