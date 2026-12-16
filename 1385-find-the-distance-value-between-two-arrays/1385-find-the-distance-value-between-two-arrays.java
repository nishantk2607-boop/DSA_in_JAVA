class Solution {
    public int findTheDistanceValue(int[] nums1, int[] nums2, int d) {
        int n = nums1.length;
        int m = nums2.length;     
        int count = 0;
        
        for(int i = 0; i < n; i++){
            boolean flag = true;
            for(int j = 0; j < m; j++){
                if(Math.abs(nums1[i] - nums2[j]) <= d){
                    flag = false;
                    break;
                }
            }
            if(flag){
                count++;
            }
            
        }
        return count;
    }
}