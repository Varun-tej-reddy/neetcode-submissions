class Solution {
    public static void all_comb(int i, int n, int k,List<Integer> temp, List<List<Integer>> f_l){
        if(temp.size() == k){
            f_l.add(new ArrayList<>(temp));
            return;
        }
        if(i > n)return;

        temp.add(i);
        all_comb(i+1,n,k,temp,f_l);
        temp.remove(temp.size()-1);
        all_comb(i+1,n,k,temp,f_l);
        
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> f_l = new ArrayList<>();
        all_comb(1,n,k,new ArrayList<>(), f_l);
        return f_l;
    }
}