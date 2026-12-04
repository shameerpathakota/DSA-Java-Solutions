class Solution {
    public int garbageCollection(String[] garbage, int[] travel) {
        int total_time_to_pick_garbage = 0;
        int max_M = 0; //it means until where M type garbage exists.
        int max_P = 0; //it means until where P type garbage exists.
        int max_G = 0; //it means until where G type garbage exists.

        for(int j = 0; j < garbage.length; j++){
            String s = garbage[j];
            for(int i = 0; i < s.length(); i++){
                char ch = s.charAt(i);
                if(ch == 'M'){
                    max_M = j;
                }
                else if(ch == 'P'){
                    max_P = j;
                }
                else {
                    max_G = j;
                }
            }

            total_time_to_pick_garbage += s.length();

        }

        for(int i = 1; i < travel.length; i++){
            travel[i] = travel[i-1] + travel[i];
        }

        total_time_to_pick_garbage += (max_M == 0) ? 0 : travel[max_M-1];
        total_time_to_pick_garbage += (max_P == 0) ? 0 : travel[max_P-1];
        total_time_to_pick_garbage += (max_G == 0) ? 0 : travel[max_G-1]; 

        return total_time_to_pick_garbage;
    }
}