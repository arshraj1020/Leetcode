class Solution {
    public int countDominantElements(int[] nums) {
         
        int count = 0;
        for (int i = 0; i <= nums.length - 1; i++) {
            if (i == 0 && i == nums.length - 1) {
                count++;
            } else if (i == 0 && i != nums.length - 1) {
                if (nums[i] >= nums[i + 1]) {
                    count++;
                }
            } else if (i == nums.length - 1 && i != 0) {
                if (nums[i] >= nums[i - 1]) {
                    count++;
                }
            } else {
                if (nums[i] >=(double) (nums[i - 1] + nums[i + 1]) / 2) {
                    count++;
                }
            }
        }
       return count; 
    }
}