class Solution {
    static int count;
    public static boolean check(int row, int col, char[][] arr){
        int n = arr.length;
        int r = row;
        int c = col;
        for(int i = r; i < n; i++){
            if(arr[i][col] == 'Q') return false;
        }
        for(int i = r; i >= 0; i--){
            if(arr[i][col] == 'Q') return false;
        }
        for(int j = c; j < n; j++){
            if(arr[row][j] == 'Q') return false;
        }
        for(int j = c; j >= 0; j--){
            if(arr[row][j] == 'Q') return false;
        }

        while(r >= 0 && c >= 0){
            if(arr[r--][c--] == 'Q') return false;
        }
        r = row;
        c = col;
        while(r < n && c >= 0){
            if(arr[r++][c--] == 'Q') return false;
        }
        r = row;
        c = col;
        while(r < n && c < n){
            if(arr[r++][c++] == 'Q') return false;
        }
        r = row;
        c = col;
        while(r >= 0 && c < n){
            if(arr[r--][c++] == 'Q') return false;
        }
        return true;

    }
    public static void queens(int col, char[][] arr){
        int n = arr.length;
        if(col == n){
            count++;
            return;
        }
        for(int i = 0; i < n; i++){
            if(check(i,col,arr)){
                arr[i][col] = 'Q';
                queens(col+1,arr);
                arr[i][col] = '.';
            }
        }
    }
    public int totalNQueens(int n) {
        count = 0;
        char[][] arr = new char[n][n];
         for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                arr[i][j] = '.';
            }
        }
        queens(0,arr);
        return count;
    }
}