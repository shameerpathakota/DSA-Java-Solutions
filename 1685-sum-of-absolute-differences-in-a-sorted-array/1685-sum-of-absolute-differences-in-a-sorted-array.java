class Solution {
    public int[] getSumAbsoluteDifferences(int[] nums) {
        int n = nums.length;

        int[] prefix = new int[n];
        prefix[0] = nums[0];

        for(int i = 1; i < n; i++){
            prefix[i] = prefix[i-1] + nums[i];
        }

        int[] ans = new int[n];
        for(int i = 0; i < n; i++){
            int leftsum = prefix[i] - nums[i];
            int rightsum = prefix[n-1] - prefix[i];

            int leftcount = i;
            int rightcount = n - i - 1;

            int left_total = leftcount * nums[i] - leftsum;
            int right_total = rightsum - rightcount * nums[i];

            ans[i] = left_total + right_total;
        }

        return ans;
    }
}