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
            rec(i,sum+nums[i],target,nums,temp,f_l);
            temp.remove(temp.size()-1);
        }
        
        rec(i+1,sum,target,nums,temp,f_l);

    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> f_l = new ArrayList<>();
        rec(0,0,target,nums,new ArrayList<>(),f_l);
        return f_l;
    }
}
