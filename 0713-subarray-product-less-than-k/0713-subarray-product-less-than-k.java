class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n = nums.length;
        int left = 0;
        int winP = 1;
        int count = 0;
        int right = 0;

        while(left<n){

            if(right == n){
                winP = 1;
                left++;
                right = left;
                if (left == n) break;
            }

            winP *= nums[right];

            if(winP<k){
                right++;
                count++;
            } 
            else{
                winP = 1;
                left++;
                right = left;

            }
        }

        return count;

    }
}