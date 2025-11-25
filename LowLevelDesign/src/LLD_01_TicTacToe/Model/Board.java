package LLD_01_TicTacToe.Model;

public class Board {
    int n;
    char[][] boardConfig;
    public Board(int x){
        n = x;
        boardConfig = new char[x][x];
        for(int i=0; i<n; ++i)for(int j=0; j<n; ++j)boardConfig[i][j]='.';
    }
    public char getPosVal(int r, int c){
        return boardConfig[r-1][c-1];
    }
    public void setPosVal(int r, int c, char ip){
        boardConfig[r-1][c-1] = ip;
    }
    public void printBoard(){
        for(int i=0; i<n; ++i) {
            for (int j = 0; j < n; ++j) System.out.printf(" " + boardConfig[i][j]);
            System.out.printf("\n");
        }
    }
    public boolean isWon(){
        for(int i=0; i<n; ++i) {
            if(boardConfig[i][0]=='.')continue;;
            boolean win = true;
            for (int j = 1; j < n; ++j) {
                if(boardConfig[i][j]!=boardConfig[i][0])win=false;
            }
            if(win)return true;
        }
        for(int j=0; j<n; ++j) {
            if(boardConfig[0][j]=='.')continue;;
            boolean win = true;
            for (int i = 1; i < n; ++i) {
                if(boardConfig[i][j]!=boardConfig[0][j])win=false;
            }
            if(win)return true;
        }
        return false;
    }
}
