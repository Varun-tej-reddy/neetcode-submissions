class Solution {

    public static void swap(int i, int ind, int[] nums){
        int temp = nums[i];
        nums[i] = nums[ind];
        nums[ind] = temp;
    }

    public static void per(int ind, int[] nums, List<List<Integer>> f_l){

        if(ind == nums.length){
            List<Integer> temp = new ArrayList<>();
            for(int i : nums)temp.add(i);
            f_l.add(new ArrayList<>(temp));
            return;
        }
        HashSet<Integer> set = new HashSet<>();
        for(int i = ind; i < nums.length; i++){
            if(set.contains(nums[i])){
                continue;
            }
            set.add(nums[i]);
            swap(i,ind,nums);
            per(ind+1,nums,f_l);
            swap(i,ind,nums);
        }
    }

    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> f_l = new ArrayList<>();
        per(0,nums,f_l);
        return f_l;
    }
}