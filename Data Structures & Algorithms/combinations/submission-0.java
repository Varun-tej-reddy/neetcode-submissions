class Solution {
    
    public static void all_comb(int n, int i, int k, List<Integer> temp, List<List<Integer>> f_l){
        if(temp.size() == k){
            f_l.add(new ArrayList<>(temp));
            return;
        }
        if(i <= n){
            temp.add(i);
            all_comb(n,i+1,k,temp,f_l);
            temp.remove(temp.size()-1);
            all_comb(n,i+1,k,temp,f_l);
        }
        
    }

    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> f_l = new ArrayList<>();
        all_comb(n,1,k,new ArrayList<Integer>(), f_l);
        return f_l;
    }
}