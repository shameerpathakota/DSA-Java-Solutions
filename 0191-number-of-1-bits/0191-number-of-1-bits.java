class Solution {
    public int hammingWeight(int n) {
        int result = 0;
        for(int i = 0; i <= 31; i++){
            int temp = (n >> i);
            if((temp & 1) == 1){
                result++;
            }
        }

        return result;
    }
}