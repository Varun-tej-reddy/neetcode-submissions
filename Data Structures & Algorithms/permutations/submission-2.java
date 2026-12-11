class Solution {

    public static void swap(int i, int ind, int[] arr){
        int temp = arr[i];
        arr[i] = arr[ind];
        arr[ind] = temp;
    }

    public static void using_swap(int ind, int[] nums, List<List<Integer>> f_l){
        if(ind == nums.length){
            List<Integer> l = new ArrayList<>();
            for(int i : nums)l.add(i);
            f_l.add(new ArrayList<>(l));
            return;
        }

        for(int i = ind; i < nums.length; i++){
            swap(i,ind,nums);
            using_swap(ind+1,nums,f_l);
            swap(i,ind,nums);
        }

    }

    public static void per(int[] nums, boolean[] visited,  List<Integer> temp, List<List<Integer>> f_l){
        if(temp.size() == nums.length){
            f_l.add(new ArrayList<>(temp));
            return;
        }

        for(int i = 0; i < nums.length; i++){
            if(!visited[i]){
                temp.add(nums[i]);
                visited[i] = true;

                per(nums,visited,temp,f_l);

                temp.remove(temp.size()-1);
                visited[i] = false;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> f_l = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        //per(nums,visited,new ArrayList<Integer>(),f_l);
        using_swap(0,nums,f_l);

        return f_l;
    }
}
