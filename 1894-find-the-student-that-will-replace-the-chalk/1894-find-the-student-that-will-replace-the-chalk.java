class Solution {
    public int chalkReplacer(int[] chalk, int k) {
        int n = chalk.length;

        long sum = 0;
        for(int num : chalk){
            sum += num;
        }

        if(sum > k){
            return find_student(chalk, k);
        }

        long remaining = k % sum;
        if(remaining == 0){
            return 0;
        }

        int i = 0;
        while(i < n && chalk[i] <= remaining){
            remaining -= chalk[i];
            i++;
        }
        return i;
    }

    int find_student(int[] chalk, int remaining){
        int i = 0;
        int n = chalk.length;
        while(i < n && chalk[i] <= remaining){
            remaining -= chalk[i];
            i++;
        }
        return i;
    }
}