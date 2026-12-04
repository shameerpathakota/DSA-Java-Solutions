class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int n = nums.length;

        for(int i = 0; i < n; i++){
            if(nums[i] % 2 == 0){
                nums[i] = 0;
            }
            else{
                nums[i] = 1;
            }
        }

        int sum = k;
        int currentsum = 0;
        int count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        for(int i = 0; i < n; i++){
            currentsum += nums[i];

            if(map.containsKey(currentsum-k)){
                count += map.get(currentsum - k);
            } 

            map.put(currentsum, map.getOrDefault(currentsum, 0)+1);
        }

        return count;
    }
}