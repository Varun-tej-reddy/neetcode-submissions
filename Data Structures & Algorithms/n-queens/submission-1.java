class Solution {

    public static boolean check(int ind_i, int ind_j, char[][] arr){
        int n = arr.length;

        for(int i = ind_i; i < n; i++){
            if(arr[i][ind_j] == 'Q')return false;
        }
        for(int i = ind_i; i >= 0; i--){
            if(arr[i][ind_j] == 'Q')return false;
        }
        for(int j = ind_j; j < n; j++){
            if(arr[ind_i][j] == 'Q')return false;
        }
        for(int j = ind_j; j >= 0; j--){
            if(arr[ind_i][j] == 'Q')return false;
        }

        int i = ind_i;
        int j = ind_j;
        
        while(i >= 0 && j >= 0){
            if(arr[i--][j--] == 'Q')return false; 

        }
        i = ind_i;
        j = ind_j;
        while(i < n && j < n){
            if(arr[i++][j++] == 'Q')return false;
        }
        i = ind_i;
        j = ind_j;

        while(i >= 0 &&  j < n){
            if(arr[i--][j++] == 'Q')return false;
        }
        i = ind_i;
        j = ind_j;
        while(i < n && j >= 0){
            if(arr[i++][j--] == 'Q')return false;
        }

        return true;

    }



    public static void queens(int col, char[][] arr, List<List<String>> f_l){
        int n = arr.length;
        if(col == n){
            List<String> temp = new ArrayList<>();
            for(int i = 0; i < n; i++){
                temp.add(new String(arr[i]));
            }
            f_l.add(temp);
            return;
        }

        for(int i = 0; i < n; i++){
            if(check(i,col,arr)){
                arr[i][col] = 'Q';
                queens(col+1,arr,f_l);
                arr[i][col] = '.';
            }
        }

    }

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> f_l = new ArrayList<>();
        char[][] arr = new char[n][n];
         for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                arr[i][j] = '.';
            }
        }

        queens(0,arr,f_l);
        return f_l;
        
    }
}
