class Solution {
    public static boolean solve(int sum, int[] nums, boolean[] visited, int target, int k){
        if(k == 0) return true;
        if(sum == target){
            return solve(0,nums,visited,target,k-1);
        }
        for(int i = 0; i < nums.length; i++){
            if(visited[i] == true)continue;
            if(nums[i] + sum > target)continue;
            visited[i] = true;
            if(solve(sum+nums[i],nums,visited,target,k))return true;
            visited[i] = false;
        }

        return false;

    }
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int tot = 0;
        for(int i : nums)tot+=i;
        if(tot%k != 0)return false;
        int target = tot/k;
        boolean visited[] = new boolean[nums.length];
        return solve(0,nums,visited,target,k);

    }
}