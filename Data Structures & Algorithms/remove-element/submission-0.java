class Solution {
    public int removeElement(int[] nums, int val) {
        int slow = 0;
        int numVal = 0;
       for(int i = 0; i < nums.length; i++) {
            if(nums[i] == val) {
                numVal++;
            }
            if(nums[i] != val ) {
                // swap
                    int temp = nums[slow];
                    nums[slow] = nums[i];
                    nums[i] = temp;
                    slow++;
                
            } 
       }

       return nums.length - numVal;

    

    }
}