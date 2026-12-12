class Solution {
    public long maxProduct(int[] nums) {
        //we can find the 2 largest numbers in the array by its absolute value.
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for(int num : nums){
            int abs = Math.abs(num);
            if(abs > max1){
                int temp = max1;
                max1 = abs;
                max2 = temp;
            }
            else if(abs > max2){
                max2 = abs;
            }
        }

        return 100000L * (long)max1 * (long)max2;

    }
}