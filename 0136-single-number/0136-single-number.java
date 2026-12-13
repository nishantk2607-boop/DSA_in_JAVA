class Solution {
    public int singleNumber(int[] nums) {
        int n = nums.length;
        int single = -1;
        Arrays.sort(nums);
        for(int i = 1; i < n;  i = i+2){
            if(nums[i] != nums[i-1]){
                single = nums[i-1];
                return single;

            }
        }
        return nums[n-1];

    }
}