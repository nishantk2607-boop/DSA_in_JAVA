class Solution {
    public List<Integer> findClosestElements(int[] nums, int k, int x) {
        int n = nums.length;
        int[] ans = new int[n];

        for(int i = 0; i < n; i++){
            ans[i] = nums[i];
        }

        for(int i = 0; i < n; i++){
            for(int j = i+1; j < n; j++){
                if(Math.abs(ans[i] - x) > Math.abs(ans[j] - x) ||
                  (Math.abs(ans[i] - x) == Math.abs(ans[j] - x) && ans[i] > ans[j])) {

                    int temp = ans[i];
                    ans[i] = ans[j];
                    ans[j] = temp;
                }
            }
        }

        List<Integer> result = new ArrayList<>();

        for(int i = 0; i < k; i++){
            result.add(ans[i]);
        }

        Collections.sort(result);
        return result;
    }
}