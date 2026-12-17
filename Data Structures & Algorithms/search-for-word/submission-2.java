class Solution {
    int r =0;
    int c =0;
    int index =0;
    public boolean rec(char board[][],String word,int r,int c,boolean vis[][],int index){
      
      if(index == word.length()){
        return true;
      }
      
     // hr
        if(c+1 < board[0].length && board[r][c+1] == word.charAt(index) && vis[r][c+1] == false){

            vis[r][c+1] = true;
            if(rec(board,word,r,c+1,vis,index+1)){
                return true;
            }
            vis[r][c+1] = false;
        }

     // hl
        if(c-1 >=0 && board[r][c-1] == word.charAt(index) && vis[r][c-1] == false){
            vis[r][c-1] = true;
            if(rec(board,word,r,c-1,vis,index+1)){
                return true;
            }
            vis[r][c-1] = false;
        }

    // vu
    if( r+1 < board.length  && board[r+1][c] == word.charAt(index) && vis[r+1][c] == false){
            vis[r+1][c] = true;
            if(rec(board,word,r+1,c,vis,index+1)){
                return true;
            }
            vis[r+1][c] = false;
        }

        // vd
        if( r-1 >=0 && board[r-1][c] == word.charAt(index) && vis[r-1][c] == false){
            vis[r-1][c] = true;
            if(rec(board,word,r-1,c,vis,index+1)){
                return true;
            }
            vis[r-1][c] = false;
        }
        
     return false;
    }
    public boolean exist(char[][] board, String word) {
        int row  = board.length;
        int column = board[0].length;
        boolean vis[][] = new boolean[row][column];
        
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                   
                    
                    if (board[i][j] == word.charAt(0)) {

                vis[i][j] = true;

                if (rec(board, word, i, j, vis, 1)) {
                    return true;
                }

                vis[i][j] = false;
                }
            }
            
        }
    return false;
    }
}
