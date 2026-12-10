class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], i);
        }

        for(int[] arr : operations){
            int x = arr[0];
            int y = arr[1];

            int index = map.get(x);
            nums[index] = y;
            map.remove(x);
            map.put(y, index);
        }

        return nums;
    }
}