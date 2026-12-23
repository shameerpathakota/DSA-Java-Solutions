class Solution {
    public int uniqueLetterString(String s) {
        int n = s.length();

        int[] prev = new int[n];
        int[] future = new int[n];

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            if(map.containsKey(ch)){
                prev[i] = map.get(ch);
                map.put(ch, i);
            }
            else{
                prev[i] = -1;
                map.put(ch, i);
            }
        }

        map.clear();


        for(int i = n-1; i >= 0; i--){
            char ch = s.charAt(i);
            if(map.containsKey(ch)){
                future[i] = map.get(ch);
                map.put(ch, i);
            }
            else{
                future[i] = n;
                map.put(ch, i);
            }
        }

        int ans = 0;
        for(int i = 0; i < n; i++){
            int prevs = prev[i];
            int fut = future[i];

            ans += ((i - prevs) * (fut - i));
        }

        return ans;
        
    }
}