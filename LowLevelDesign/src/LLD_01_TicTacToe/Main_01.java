package LLD_01_TicTacToe;

import LLD_01_TicTacToe.Model.Board;
import LLD_01_TicTacToe.Model.PieceType;
import LLD_01_TicTacToe.Model.Player;

import java.util.Scanner;

public class Main_01 {
    public static void main(String[] args) {
        System.out.println("Main class loaded");
        Scanner sc = new Scanner(System.in);

        System.out.println("Loading TicTacToe\n Enter board size: ");
        int n = sc.nextInt(); sc.nextLine();

        // 1. Initialize board (with size)
        Board board = new Board(n);

        // 2. Initialize both players (with names and pieceType)
        System.out.println("Enter player 1 name");
        String player1_name = sc.nextLine();
        System.out.println("Enter player 2 name");
        String player2_name = sc.nextLine();
        Player player1 = new Player(player1_name, PieceType.X);
        Player player2 = new Player(player2_name, PieceType.O);

        // 3. Start playing
        System.out.println("Enter row column in 1 based indexing starting from top left (1,1)");
        String winner = "";
        board.printBoard();
        for(int serve=1; serve<=n*n; ++serve){
            int r = sc.nextInt();
            int c = sc.nextInt();

            if(r<1 || r>n || c<1 || c>n || board.getPosVal(r,c)!=null) {
                // invalid
                if(serve%2==0)winner=player1.getName();
                else winner=player2.getName();
            }
            else{
                board.setPosVal(r,c,serve%2==0? player2.getPiece() : player1.getPiece());
            }

            board.printBoard();

            // check if current won
            if(board.isWon())winner = serve%2==0? player2.getName() : player1.getName();

            if(!winner.isEmpty()){
                System.out.println("Winner is : " + winner);
                break;
            }
        }
        if(winner.isEmpty())System.out.println("Draw");

    }
}

/*
* we need player (2), board(1, 3*3), keys(2, O and X)
*
* Logic
* Main fn will have Board and Player, Player will have PieceType and name
* Board have 2d array (of PieceType)
* 
*
*
*
* Relationships--------
* has a - composition
* is a - inheritance
* Main_01 "has a" Player
* Main_01 "has a" Board
* Player "has a" PieceType
* Board "has a" PieceType
*
*
* */

/*
* Pending Works
* diagonal check left
* board size 1 case handle left
* can put all logic in while loop and give option to restart
* */