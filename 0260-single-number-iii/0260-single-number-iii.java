class Solution {
    public int[] singleNumber(int[] nums) {
        int xor = 0;
        for(int num : nums){
            xor ^= num;
        }

        int mask = xor & (-xor);

        int group_a = 0;
        int group_b = 0;

        for(int i = 0; i < nums.length; i++){
            if((mask & nums[i]) != 0){
                group_a ^= nums[i];
            }
            else{
                group_b ^= nums[i];
            }
        }

        return new int[] {group_a, group_b};
    }
}