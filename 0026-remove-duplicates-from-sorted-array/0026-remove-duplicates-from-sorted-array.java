class Solution {
    public int removeDuplicates(int[] nums) {
        int i = 0; // slow pointer

        for (int j = 1; j < nums.length; j++) { // fast pointer
            if (nums[j] != nums[i]) {
                i++;   // unique elements
                nums[i] = nums[j]; // place next unique element
            }
        }

        return i + 1; // k = count of unique elements
    }
}