class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>>sol=new ArrayList<>();
        char [][]board=new char[n][n];
        for (int i=0; i<n; i++){
            Arrays.fill(board[i],'.');
        }
        backtrack(sol,board,0,n);
        return sol;
        
    }

    void backtrack(List<List<String>>sol, char board[][], int row, int n){
        if (row==n){
            sol.add(construct(board));
            return;
        }
        for (int col=0; col<n; col++){
            if (safe(board,row,col,n)){
                board[row][col]='Q';
                backtrack(sol,board,row+1,n);
                board[row][col]='.';
            }
        }
    }

    boolean safe(char[][]board, int row,int col,int n){
        for(int i=row-1; i>=0; i--){
            if (board[i][col]=='Q') return false;
        }
        for(int i=row-1, j=col-1; i>=0 && j>=0; i--,j--){
            if (board[i][j]=='Q') return false;
    }

     for(int i=row-1, j=col+1; i>=0 && j<n; i--,j++){
            if (board[i][j]=='Q') return false;
     }
     return true;
}

List<String>construct(char [][] board){
    List<String>res=new ArrayList<>();
    for (char []row:board){
        res.add(new String(row));
    }
    return res;
   }
}