class Solution {
    public int chalkReplacer(int[] chalk, int k) {
        int i = 0;
        int n = chalk.length;

        while(chalk[i] <= k){
            k -= chalk[i];
            i++;
            if(i == n){
                i = 0;
            }
        }

        return i;
    }
}