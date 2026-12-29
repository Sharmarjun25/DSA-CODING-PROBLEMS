class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long min = Long.MAX_VALUE;
        long sum  = 0;
        long left = 0;
        for(int i = 0 ; i < n ; i++){
            sum = sum + nums[i];
        }
        int ans = 0;
        for(int i = 0 ; i < n ; i++){
             left = left + nums[i];
            long lavg = left / (i+1);
            long ravg = 0;
            if(i != n-1){
                ravg = (sum - left) / (n-i-1);
            }
            long diff = Math.abs(lavg - ravg);
            if(diff < min){
                min = diff;
                ans = i;
                //break;
            }
        }
        return ans;
    }
}