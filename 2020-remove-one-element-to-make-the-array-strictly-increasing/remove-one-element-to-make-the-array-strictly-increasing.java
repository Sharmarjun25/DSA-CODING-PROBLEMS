class Solution {
    public boolean canBeIncreasing(int[] nums) {
        //int count = 0;
        /*boolean ans = true;
        for(int i = 0 ; i < nums.length-1 ; i++){
            nums[i] = nums[i+1];
            if(nums[i] > nums[i+1]){
                ans = false;
            }
        }
        return ans;*/
        int count = 0;
        int n = nums.length;
        for(int i = 1 ; i < n && count < 2 ; i++ ){
            if(nums[i-1] >= nums[i]){
                count++;
                if(i > 1 && nums[i-2] >= nums[i]){
                    nums[i] = nums[i-1];
                }
            }

        }
        return count < 2;
    }
}