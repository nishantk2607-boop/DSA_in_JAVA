class Solution {
    public int[] plusOne(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n+1];
        for(int i = n-1; i >= 0; i--){
            if(nums[i] < 9){
                nums[i]++;
                return nums;
            }
            nums[i] = 0;            
            ans[0] = 1;           
        }
        return ans;

    }
}