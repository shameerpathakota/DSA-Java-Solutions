class Solution {
    public int firstMatchingIndex(String s) {
        int index = -1;
        int n = s.length();
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == s.charAt(n - i - 1)){
                index = i;
                break;
            }
        }
        return index;
    }
}