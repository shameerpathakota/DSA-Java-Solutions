class Solution {
    public static boolean matchReplacement(String s, String sub, char[][] mappings) {
        if(s.contains(sub)){
            return true;
        }
        HashMap<Character, StringBuilder> map = new HashMap<>();
        for(char[] chars : mappings){
            char c = chars[0];
            char replace = chars[1];
            map.put(c, map.getOrDefault(c, new StringBuilder()).append(replace));
        }


        StringBuilder s1 = new StringBuilder();
        int m = s.length();
        int n = sub.length();

        for(int i = 0; i < n; i++){
            s1.append(s.charAt(i));
        }

        if(solve(s1, sub, map)){
            return true;
        }

        for(int i = n; i < m; i++){
            s1.deleteCharAt(0);
            s1.append(s.charAt(i));
            if(solve(s1, sub, map)){
                return true;
            }
        }

        return false;
    }

   static boolean solve(StringBuilder s1, String s2, HashMap<Character, StringBuilder> map){
        int i = 0;
        while(i < s1.length()){
            if(s1.charAt(i) == s2.charAt(i)){
                i++;
            }
            else{
                if(map.containsKey(s2.charAt(i))){
                    StringBuilder temp = map.get(s2.charAt(i));
                    if(temp.indexOf(String.valueOf(s1.charAt(i))) != -1){
                        i++;
                    }
                    else{
                        return false;
                    }
                }
                else{
                    return false;
                }
            }
        }

        return true;
    }
}