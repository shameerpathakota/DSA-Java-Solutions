class Solution {
    public int singleNumber(int[] nums) {
        int result = 0;

        for(int k = 0; k <= 31; k++){
            int temp = (1 << k);

            int count_ones = 0;
            int count_zeros = 0;

            for(int num : nums){
                if((num & temp) != 0){
                    count_ones++;
                }
                else{
                    count_zeros++;
                }
            }

            if(count_ones % 3 != 0){
                result = (result | temp);
            }
        }

        return result;
    }
}