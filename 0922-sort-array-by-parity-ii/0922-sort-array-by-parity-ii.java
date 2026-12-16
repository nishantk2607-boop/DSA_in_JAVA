class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int n = nums.length;
        int [] ans = new int[n];
        int i = 0;        
        int k = 0;
        int j = 1;
        while(i != n){
            if(nums[i] % 2 == 0 ){
                ans[k] = nums[i];
                k += 2;
            }
            else{
                ans[j] = nums[i];
                j += 2;
            }
            i++;
        }
        return ans;
        
    }
}