class Solution {
    public static void rec_sub(int[] nums, int i, List<Integer> temp, List<List<Integer>> f_l){

        if (i == nums.length) {
            f_l.add(new ArrayList<>(temp));
            return;
        }

        temp.add(nums[i]);
        rec_sub(nums,i+1,temp,f_l);
        temp.remove(temp.size()-1);
        rec_sub(nums,i+1,temp,f_l);
    }


    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> f_l = new ArrayList<>();
        rec_sub(nums,0,new ArrayList<>(),f_l);
        return f_l;
    }
}
