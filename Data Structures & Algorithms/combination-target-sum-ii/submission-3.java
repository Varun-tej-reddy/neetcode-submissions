class Solution {
    public static void rec_sum_sub(int i, int[] nums, int target, int sum, List<Integer> temp, List<List<Integer>> f_l){

        if(sum == target){
            f_l.add(new ArrayList<>(temp));
            return;
        }

        if (i == nums.length) {
            return;
        }
        if(sum + nums[i] <= target){
            sum+=nums[i];
            temp.add(nums[i]);
            rec_sum_sub(i+1,nums,target,sum,temp,f_l);

            sum-=nums[i];
            temp.remove(temp.size()-1);
        }

        while(i+1 < nums.length && nums[i] == nums[i+1])i++;
        
        rec_sum_sub(i+1,nums,target,sum,temp,f_l);


    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> f_l = new ArrayList<>();
        Arrays.sort(candidates);
        rec_sum_sub(0,candidates,target,0,new ArrayList<>(),f_l);
        return f_l;
    }
}
