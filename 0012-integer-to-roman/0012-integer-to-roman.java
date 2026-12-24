class Solution {
    public String intToRoman(int num) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(4);
        list.add(5);
        list.add(9);
        list.add(10);
        list.add(50);
        list.add(100);
        list.add(900);
        list.add(400);
        list.add(90);
        list.add(40);
        list.add(500);
        list.add(1000);

        list.sort(Comparator.reverseOrder());
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "I");
        map.put(4, "IV");
        map.put(5, "V");
        map.put(9, "IX");
        map.put(10, "X");
        map.put(40, "XL");
        map.put(50, "L");
        map.put(90, "XC");
        map.put(100, "C");
        map.put(400, "CD");
        map.put(500, "D");
        map.put(900, "CM");
        map.put(1000, "M");

        int i = 0;
        StringBuilder result = new StringBuilder();
        while(num > 0){
            while(num >= list.get(i)){
                num -= list.get(i);
                result.append(map.get(list.get(i)));
            }
            i++;
        }

        return result.toString();
    }
}