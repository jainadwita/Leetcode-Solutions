class Solution {
    public void moveZeroes(int[] nums) {
        int low = 0;
        for (int mid = 0; mid < nums.length; mid++) {
            if(nums[low]!= 0){
                low++;
            }
            else if(nums[mid]!=0){
                nums[low] = nums[mid];
                nums[mid] = 0;
                low++;
            }
            
        }
    }
}