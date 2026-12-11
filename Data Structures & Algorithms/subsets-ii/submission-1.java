class Solution {
    public static void sub_2(int i, int[] nums, List<Integer> temp, List<List<Integer>> f_l){
        if(i == nums.length){
            f_l.add(new ArrayList<>(temp));
            return;
        }

        temp.add(nums[i]);
        sub_2(i+1,nums,temp,f_l);
        temp.remove(temp.size()-1);
        int ind = i+1;
        while(ind < nums.length && nums[i] == nums[ind])ind++;
        sub_2(ind,nums,temp,f_l);

    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> f_l = new ArrayList<>();
        Arrays.sort(nums);
        sub_2(0,nums,new ArrayList<>(), f_l);
        return f_l;
    }
}
