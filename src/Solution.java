public class Solution {
    public boolean canJump(int[] nums) {
        /**
         * Solved using dynamic programming
         */

        int finall = nums.length - 1;

        for (int i = nums.length - 2; i >= 0; i--) {
            if (i + nums[i] >= finall) {
                finall = i;
            }
        }
        if (finall == 0) {
            return true;            
        } else {
            return false;
        }
    }

}
