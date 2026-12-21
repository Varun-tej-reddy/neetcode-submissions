class Solution {
    public static int jump(int i, int[] cost, int[] dp){
        if(i == 0 || i == 1) return cost[i];

        if(dp[i] != -1) return dp[i];

        int left = cost[i] + jump(i-1,cost,dp);

        int right = cost[i] + jump(i-2,cost,dp);

        return dp[i] = Math.min(left,right);
    }
    public int minCostClimbingStairs(int[] cost) {
        int[] dp = new int[cost.length]; 
        Arrays.fill(dp, -1);
        return Math.min(jump(cost.length-1, cost, dp),jump(cost.length-2, cost, dp));

    }
}
