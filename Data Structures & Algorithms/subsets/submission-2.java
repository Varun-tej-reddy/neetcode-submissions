class Solution {
    public static void rec(int i, int[] nums, List<Integer> temp , List<List<Integer>> f_l){
        if(i == nums.length){
            f_l.add(new ArrayList<>(temp));
            return;
        }

        temp.add(nums[i]);
        rec(i+1,nums,temp,f_l);
        temp.remove(temp.size()-1);
        rec(i+1,nums,temp,f_l);

    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> f_l = new ArrayList<>();
        rec(0,nums,new ArrayList<>(), f_l);
        return f_l;
    }
}
