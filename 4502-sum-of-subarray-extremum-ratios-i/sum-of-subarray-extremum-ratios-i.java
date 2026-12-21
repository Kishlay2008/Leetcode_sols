class Solution {
    public double extremumRatioSum(int[] nums) {
        double totalSum = 0.0;
        for(int i = 0; i < nums.length; i++){
            int mx = nums[i];
            int mn = nums[i];
            for(int j = i; j < nums.length; j++){
                mx = Math.max(mx,nums[j]);
                mn = Math.min(mn,nums[j]);
                totalSum += (double) mx/mn;
            }
        }
        return totalSum;
    }
}