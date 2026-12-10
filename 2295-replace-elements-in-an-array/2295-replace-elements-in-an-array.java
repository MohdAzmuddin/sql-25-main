
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        for(int i = 0; i < operations.length; i++) {

            int old = operations[i][0];
            int neww = operations[i][1];

            for(int j = 0; j < nums.length; j++) {
                if(nums[j] == old) {
                    nums[j] = neww;
                    break;
                }
            }
        }

        return nums;
    }
}
