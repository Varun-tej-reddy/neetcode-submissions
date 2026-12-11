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
            rec_sum_sub(i,nums,target,sum,temp,f_l);

            sum-=nums[i];
            temp.remove(temp.size()-1);
        }
        
        rec_sum_sub(i+1,nums,target,sum,temp,f_l);
    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> f_l = new ArrayList<>();
        rec_sum_sub(0,nums,target,0,new ArrayList<>(),f_l);
        return f_l;
    }
}
