class Solution {
    public int removeDuplicates(int[] nums) {
        int k = nums.length;
        int cm = 1;
        int off = 0;
        int res = 1;
        while(cm < k){
            if (nums[cm] ==nums[cm-1]){
                cm++;
                continue;
            }else{
                nums[off+1]=nums[cm];
                off++;
                cm++;
                res++;
            }
           
        } return res;
    }
}