class Solution {
    public int countVowelSubstrings(String word) {
        int n = word.length();
        int ans = 0;

        for(int i = 0; i < n; i++){
            if(n - i < 5){
                return ans;
            }
            HashMap<Character, Integer> map = new HashMap<>();
            for(int j = i; j < n; j++){
                char ch = word.charAt(j);
                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                    map.put(ch, map.getOrDefault(ch, 0)+1);
                    if(map.size() == 5){
                        ans += 1;
                    }
                }
                else{
                    break;
                }
                
            }
               
        }

        return ans;
    }
}