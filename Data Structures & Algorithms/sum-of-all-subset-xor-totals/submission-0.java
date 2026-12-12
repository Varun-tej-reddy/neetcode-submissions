class Solution {

    public static int sub_xor(int i, int[] nums, List<Integer> temp, int tot){

        if(i == nums.length && !temp.isEmpty()){
            int sub_tot = 0;
            for(int val : temp){
                sub_tot^=val;
            }
            return sub_tot;
        }
        if(i == nums.length) return 0;

        temp.add(nums[i]);
        int a = sub_xor(i+1,nums,temp,tot);
        temp.remove(temp.size()-1);
        int b = sub_xor(i+1,nums,temp,tot);
        return a + b;

    }

    public int subsetXORSum(int[] nums) {
        return sub_xor(0,nums,new ArrayList<>(),0);
    }   
}