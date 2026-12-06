class Solution {
    public int waysToSplitArray(int[] nums) {
        int n = nums.length;

        long[] prefix = new long[n];
        prefix[0] = nums[0];

        for(int i = 1; i < n; i++){
            prefix[i] = prefix[i-1] + nums[i];
        }

        int splits = 0;

        for(int i = 0; i < n-1; i++){
            long left_sum = prefix[i];
            long right_sum = prefix[n-1] - prefix[i];

            if(left_sum >= right_sum){
                splits++;
            }
        }

        return splits;
    }
}