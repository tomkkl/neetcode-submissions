class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Key = nums[i], value = i
        // Use the difference to find the target

        int [] ans = new int[2];
        Map<Integer, Integer> info = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {


            if(info.containsKey(target - nums[i])) {
                ans[0] = info.get(target-nums[i]);
                ans[1] = i;
                break;
            }

            info.put(nums[i], i);
        }



        return ans;
    }
}
