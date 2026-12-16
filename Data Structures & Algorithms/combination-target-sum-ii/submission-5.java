class Solution {
    public static void rec(int i , int sum, int target,int[] nums, List<Integer> temp, List<List<Integer>> f_l){
        if(sum == target){
            f_l.add(new ArrayList<>(temp));
            return;
        }
        if(i == nums.length){
            return;   
        }
        if(sum < target){
            temp.add(nums[i]);
            rec(i+1,sum+nums[i],target,nums,temp,f_l);
            temp.remove(temp.size()-1);
        }
        int next = i+1;
        while(next < nums.length && nums[next] == nums[i])next++;
        rec(next,sum,target,nums,temp,f_l);

    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> f_l = new ArrayList<>();
        Arrays.sort(candidates);
        rec(0,0,target,candidates,new ArrayList<>(),f_l);
        return f_l;
    }
}
