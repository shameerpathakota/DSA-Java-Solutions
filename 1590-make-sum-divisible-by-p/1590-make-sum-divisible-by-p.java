class Solution {
    public int minSubarray(int[] nums, int p) {
        int n = nums.length;
        int total_sum = 0;

        for(int num : nums){
            total_sum = (total_sum + num) % p;
        }

        int target = total_sum % p;
        if(target == 0){
            return 0;
        }

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int curr_sum = 0;
        int min_length = n;

        for(int i = 0; i < n; i++){
            curr_sum = (curr_sum + nums[i]) % p;

            int rem = (curr_sum - target + p) % p;
            if(map.containsKey(rem)){
                int length = i - map.get(rem);
                if(min_length > length){
                    min_length = length;
                }
            }
            map.put(curr_sum, i);
        }

        return min_length == n ? -1 : min_length;
    }
}