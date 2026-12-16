class Solution {
    public boolean checkIfExist(int[] nums) {
        int n = nums.length;        
        for(int i = 0; i < n; i++){
            for(int j = i+1; j < n; j++){
                if(nums[i] == 2*nums[j] || nums[j] == 2*nums[i]){
                    return true;
                }
            }
        }
        return false;
    }
}