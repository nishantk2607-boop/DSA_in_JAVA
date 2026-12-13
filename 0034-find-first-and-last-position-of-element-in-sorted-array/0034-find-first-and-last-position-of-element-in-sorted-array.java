class Solution {
    public int[] searchRange(int[] nums, int target) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = nums.length;
        int lo = 0;
        int hi = n-1;
        int idx1 = -1;
        while(lo <= hi){
           int mid = (lo + hi)/2;
           if(nums[mid] > target){
               hi = mid -1;
            }
            else if(nums[mid] < target){
                lo = mid + 1;
            }
            else{
                idx1 = mid;
                hi = mid -1;
            }
        }
        lo = 0;
        hi = n -1;
        int idx2 = -1;
        while(lo <= hi){
            int mid = (lo + hi)/2;
            if(nums[mid] < target){
                lo = mid + 1;
            }
            else if(nums[mid] > target){
                hi = mid - 1;
            }
            else{
                idx2 = mid;
                lo = mid + 1;
            }
        }
        ans.add(idx1);
        ans.add(idx2);
    return new int[] {idx1, idx2};
    }

}