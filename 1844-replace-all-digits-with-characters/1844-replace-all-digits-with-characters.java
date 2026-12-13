class Solution {
    public static String replaceDigits(String s) {

        char[] arr = s.toCharArray();
        for(int i = 1; i < s.length(); i += 2){
            char c = shift(s.charAt(i-1), s.charAt(i) - '0');
            arr[i] = c;
        }

        return new String(arr);

    }

    static char shift(char c1, int num){
        return c1 += num;
    }
}