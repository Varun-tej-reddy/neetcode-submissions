class Solution {

    public static void gen_param(int open, int close, int n, String temp, List<String> f_l){
        if(open == n && close == n){
            f_l.add(temp);
            return;
        }

        if(open < n){
            gen_param(open+1, close, n, temp+"(", f_l);
        }

        if(close < n && open > close){
            gen_param(open, close+1, n, temp+")", f_l);
        }

    }

    public List<String> generateParenthesis(int n) {
        List<String> f_l = new ArrayList<>();
        gen_param(0,0,n,"",f_l);
        return f_l;
    }
}
