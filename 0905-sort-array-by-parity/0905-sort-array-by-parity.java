class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int n = nums.length;
        int i = 0;
        int l = 0;
        int k = 0;
        int [] ans = new int[n];
        int [] temp = new int[n];
        while(i != n){
            if(nums[i] % 2 == 0){
                ans[k] = nums[i];
                k++;                
            }
            else{
                temp[l] = nums[i];
                l++;
            }
            i++;
        }
        for(int j = 0; j < l; j++){
            ans[k] = temp[j];
            k++;
        }
        return ans;
    }
}