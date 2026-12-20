class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long ans = 0;
        for(int i = 0; i < n; i++){
            long l = Integer.MIN_VALUE;
            long s = Integer.MAX_VALUE;
            for(int j = i; j < n; j++){
                if(nums[j] > l){
                    l = nums[j];
                }
                if(nums[j] < s){
                    s = nums[j];
                }

                ans += (l - s);
            }
        }

        return ans;
    }
}