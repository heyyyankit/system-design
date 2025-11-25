package LLD_01_TicTacToe.Model;

public class Board {
    int n;
    PieceType[][] boardConfig;
    public Board(int x){
        n = x;
        boardConfig = new PieceType[x][x];
    }
    public PieceType getPosVal(int r, int c){
        return boardConfig[r-1][c-1];
    }
    public void setPosVal(int r, int c, PieceType ip){
        boardConfig[r-1][c-1] = ip;
    }
    public void printBoard(){
        for(int i=0; i<n; ++i) {
            for (int j = 0; j < n; ++j) System.out.printf(" " + (boardConfig[i][j]==null? "." : boardConfig[i][j]));
            System.out.printf("\n");
        }
    }
    public boolean isWon(){
        for(int i=0; i<n; ++i) {
            if(boardConfig[i][0]==null)continue;;
            boolean win = true;
            for (int j = 1; j < n; ++j) {
                if(boardConfig[i][j]!=boardConfig[i][0])win=false;
            }
            if(win)return true;
        }
        for(int j=0; j<n; ++j) {
            if(boardConfig[0][j]==null)continue;;
            boolean win = true;
            for (int i = 1; i < n; ++i) {
                if(boardConfig[i][j]!=boardConfig[0][j])win=false;
            }
            if(win)return true;
        }
        return false;
    }
}
