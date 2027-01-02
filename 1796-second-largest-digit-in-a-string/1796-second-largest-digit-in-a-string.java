class Solution {
    public int secondHighest(String s) {
        int max1 = -1;
        int max2 = -1;

        int n = s.length();
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            
            boolean flag = Character.isDigit(ch);
            if(flag){
                int num = ch - '0';
                if(num > max1){
                    int temp = max1;
                    max1 = num;
                    max2 = temp;
                }
                else if(num > max2 && num < max1){
                    max2 = num;
                }
            }
        }

        return max2;
    }
}