class Solution {
    public static void swap(int i, int j, int[] nums){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public static void swap_all(int i, int j, int[] nums){
        while (i < j) {
            swap(i, j, nums);
            i++;
            j--;
        }
    }
    public void nextPermutation(int[] nums) {
        if(nums.length <= 1)return;
        int piviot = 0;
        for(int i = nums.length-2; i >= 0 ; i--){
            if(nums[i] < nums[i+1]){
                piviot = i+1;
                break;
            }
        }
        if(piviot == 0){
            swap_all(0,nums.length-1,nums);
            return;
        }
        if(piviot == nums.length-1){
            swap(piviot-1,piviot,nums);
            return;
        }
        for(int i = nums.length-1; i >= piviot; i--){
            if(nums[i] > nums[piviot -1]){
                swap(piviot-1,i,nums);
                break;
            }
        }
        swap_all(piviot,nums.length-1,nums);
        return;
    }
}