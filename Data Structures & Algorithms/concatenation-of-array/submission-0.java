class Solution {
    public int[] getConcatenation(int[] nums) {
        int [] ans = new int[nums.length * 2]; // ans will be 2 times length of nums

        for(int i = 0; i < nums.length; i++) {
            ans[i] = nums[i];
            ans[nums.length + i] = nums[i];
        }
        return ans;
    }
}