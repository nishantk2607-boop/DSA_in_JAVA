class Solution {
    public void duplicateZeros(int[] nums) {
        int n = nums.length;
        int [] ans = new int[n];
        int k = 0;
        for(int i = 0; i < n; i++){
            if(k < n){
                ans[k] = nums[i];
                k++;
            }
            if(nums[i] == 0 && k < n){
                ans[k] = 0;
                k++;
            }
        }
        for(int i = 0; i < n; i++){
            nums[i] = ans[i];
        }           

    }
}