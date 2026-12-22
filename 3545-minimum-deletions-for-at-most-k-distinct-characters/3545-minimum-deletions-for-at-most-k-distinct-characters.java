class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }

        if(map.size() <= k){
            return 0;
        }

        int min_operations = 0;
        ArrayList<Integer> list = new ArrayList<>();
        

        for(Integer val : map.values()){
            list.add(val);
        }

        list.sort(null);
        int i = 0;

        while(i < list.size() && list.size() > k){
            min_operations += list.get(i);
            list.remove(i);
        }

        return min_operations;
    }
}