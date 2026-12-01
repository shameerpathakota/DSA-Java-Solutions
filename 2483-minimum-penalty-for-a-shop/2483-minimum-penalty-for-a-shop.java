class Solution {
    public int bestClosingTime(String customers) {
        int n = customers.length();
        int[] prefix = new int[n+1];
        int[] suffix = new int[n+1];

        prefix[0] = 0;
        suffix[n] = 0;

        for(int i = 1; i <= n; i++){
            if(customers.charAt(i-1) == 'N'){
                prefix[i] = prefix[i-1] + 1;
            }
            else{
                prefix[i] = prefix[i-1];
            }
        }

        for(int i = n-1; i >= 0; i--){
            if(customers.charAt(i) == 'Y'){
                suffix[i] = suffix[i+1] + 1;
            }
            else{
                suffix[i] = suffix[i+1];
            }
        }

        int result_index = -1;
        int min_penalty = Integer.MAX_VALUE;

        for(int i = 0; i <= n; i++){
            if(prefix[i] + suffix[i] < min_penalty){
                min_penalty = prefix[i] + suffix[i];
                result_index = i;
            }
        }

        return result_index;

    }
}