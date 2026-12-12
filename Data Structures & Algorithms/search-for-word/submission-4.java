class Solution {
    public static boolean check(int i, int j, char[][] board, String word, boolean[][] visisted, int ind){
        if(ind == word.length()) return true;
        if(i < 0 || j < 0|| i >= board.length || j >= board[0].length || board[i][j] != word.charAt(ind) || visisted[i][j] == true ) {
            return false;
        }
        visisted[i][j] = true;
        boolean a =  check(i+1,j,board,word,visisted,ind+1);
        boolean b =  check(i-1,j,board,word,visisted,ind+1);
        boolean c =  check(i,j+1,board,word,visisted,ind+1);
        boolean d =  check(i,j-1,board,word,visisted,ind+1);
        visisted[i][j] = false;
        return a || b || c || d;

    }
    public boolean exist(char[][] board, String word) {

        boolean[][] visisted = new boolean[board.length][board[0].length];
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(board[i][j] == word.charAt(0)){
                    if(check(i,j,board,word,visisted,0)) return true;
                }
            }
        }

        return false;
    }
}
