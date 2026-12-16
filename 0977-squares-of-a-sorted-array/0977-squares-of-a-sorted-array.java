class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int i = 0;       
        while(i != n){
            nums[i] = nums[i] * nums[i];
            i++;           
        }
        Arrays.sort(nums);
        return nums;

    }
}