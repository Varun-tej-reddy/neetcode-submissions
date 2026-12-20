class Solution {
    public static boolean solve(int ind, int sum, int[] nums, boolean[] visited, int target, int k){
        if(k == 0) return true;
        if(sum == target){
            return solve(0,0,nums,visited,target,k-1);
        }
        for(int i = ind; i < nums.length; i++){
            if(visited[i] == true)continue;
            if(nums[i] + sum > target)continue;
            visited[i] = true;
            if(solve(i+1,sum+nums[i],nums,visited,target,k)) return true;
            visited[i] = false;
        }
        return false;
    }
    public boolean canPartitionKSubsets(int[] nums, int k) {
        Arrays.sort(nums);
        int tot = 0;
        for(int i : nums)tot+=i;
        if(tot%k != 0)return false;
        int target = tot/k;
        boolean visited[] = new boolean[nums.length];
        return solve(0,0,nums,visited,target,k);
    }
}