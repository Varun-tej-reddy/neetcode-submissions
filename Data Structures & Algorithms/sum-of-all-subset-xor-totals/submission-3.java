class Solution {
    public static int rec(int i, int[] nums, int xor){
        if(i == nums.length)return xor;

        int a = rec(i+1,nums,xor^nums[i]);
        int b = rec(i+1,nums,xor);
        return a+b;
    }
    public int subsetXORSum(int[] nums) {
        return rec(0,nums,0);

    }
}