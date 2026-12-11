class Solution {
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
        per(nums,visited,new ArrayList<Integer>(),f_l);
        return f_l;
    }
}
