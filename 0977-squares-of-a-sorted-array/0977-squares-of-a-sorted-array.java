class Solution {
    public int[] sortedSquares(int[] nums) {
        int i = 0;
        int j = nums.length - 1;
        int id = nums.length - 1;

        int n = nums.length;
        int[] res = new int[n];

        while (i <= j) {

            if (nums[i] * nums[i] > nums[j] * nums[j]) {
                res[id] = nums[i] * nums[i];
                i++;
            } else {
                res[id] = nums[j] * nums[j];
                j--;
            }

            id--;
        }

        return res;
    }
}
    