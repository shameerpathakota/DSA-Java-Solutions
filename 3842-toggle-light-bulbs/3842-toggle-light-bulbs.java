class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = bulbs.size();
        List<Integer> result = new ArrayList<>();

        for(int i = 0; i < n; i++){
            map.put(bulbs.get(i), map.getOrDefault(bulbs.get(i), 0) + 1);
        }

        for(int i = 1; i <= 100; i++){
            if(map.containsKey(i)){
                int count = map.get(i);
                if(count % 2 != 0){
                    result.add(i);
                }
            }
        }

        return result;

    }
}