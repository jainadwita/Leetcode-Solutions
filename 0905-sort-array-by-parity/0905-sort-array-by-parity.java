class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int low = 0;
    
        for(int mid = 0; mid<nums.length; mid++){
            if(nums[low]%2 == 0){
                low++;
            }
            else if(nums[mid]%2 == 0 && nums[low]%2 != 0 ){
                int temp = nums[low]; 
                nums[low] = nums[mid]; 
                nums[mid] = temp;
                low++;
            }
        }
        

        return nums;
    }
}