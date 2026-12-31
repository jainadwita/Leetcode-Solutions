class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;

        // window length is not fixed.
        int windowSum = 0;
        int max = 0;
        for(int i = 0; i<n; i++){
            if(nums[i]!=1){
                max = Math.max(windowSum,max);
                windowSum = 0;
            }else{
                windowSum += 1;
            }
        }

        max = Math.max(windowSum,max);

        return max;
    }
}