class Solution {
    public static int house1(int i, int[] nums, int[] dp, int n){
        if(i > n)return 0;

        if(dp[i] != -1) return dp[i];

        int left = nums[i] + house1(i+2, nums, dp, n);
        int right = house1(i+1, nums, dp, n);

        return dp[i] = Math.max(left, right);
    }
    public static int house2(int i, int[] nums, int[] dp, int n){
        if(i > n)return 0;

        if(dp[i] != -1) return dp[i];

        int left = nums[i] + house2(i+2, nums, dp, n);
        int right = house2(i+1, nums, dp, n);

        return dp[i] = Math.max(left, right);
    }
    public int rob(int[] nums) {
        if(nums.length == 1) return nums[0];
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        int left = house1(0,nums,dp,nums.length-2);
        Arrays.fill(dp, -1);
        int right = house2(1,nums,dp,nums.length-1);
        return Math.max(left, right);
    }
}
