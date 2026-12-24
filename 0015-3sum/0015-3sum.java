class Solution {
  List<List<Integer>> result;
  public List<List<Integer>> threeSum(int[] nums) {
    result = new ArrayList<>();
    Arrays.sort(nums);
    int n = nums.length;

    for(int i = 0; i <= n-3; i++){
      if(i > 0 && nums[i] == nums[i-1]){
        continue;
      }

      int target = -nums[i];

      twoSum(nums, target, i+1, n-1);
    }

    return result;
  }

  void twoSum(int[] nums, int target, int i, int j){
    while(i < j){
      if(nums[i] + nums[j] > target){
        j--;
      }
      else if(nums[i] + nums[j] < target){
        i++;
      }
      else{
        result.add(Arrays.asList(-target, nums[i], nums[j]));
        while(i < j && nums[i] == nums[i+1]) i++;
        while(i < j && nums[j] == nums[j-1]) j--;
        i++;
        j--;
      }
    }
  }
}