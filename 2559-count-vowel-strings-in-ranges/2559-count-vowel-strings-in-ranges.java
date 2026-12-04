class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        int m = queries.length;
        int[] ans = new int[m];

        int[] prefix = new int[words.length];
        prefix[0] = check(words[0]) ? 1 : 0;
        for(int i = 1; i < words.length; i++){
            String s = words[i];
            prefix[i] = check(s) ? prefix[i-1] + 1 : prefix[i-1];
        }

        int index = 0;

        for(int[] q : queries){
            int s = q[0];
            int e = q[1];

            ans[index++] = prefix[e] - (s == 0 ? 0 : prefix[s - 1]);
            
        }

        return ans;
    }

    boolean check(String s){
        char ch1 = s.charAt(0);
        char ch2 = s.charAt(s.length() - 1);

        if((ch1 == 'a' || ch1 == 'e' || ch1 == 'i' || ch1 == 'o' || ch1 == 'u') && (ch2 == 'a' || ch2 == 'e' || ch2 == 'i' || ch2 == 'o' || ch2 == 'u')){
            return true;
        }

        return false;
    }
}