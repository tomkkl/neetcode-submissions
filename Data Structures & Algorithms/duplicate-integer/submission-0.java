class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();


        for(int i = 0; i < nums.length; i++) {
            if(seen.contains(nums[i])) { // if duplicate then return true
                return true;
            } else { // add to set
                seen.add(nums[i]);
            }
        }


        return false; 
    }
}