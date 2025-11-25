package LLD_01_TicTacToe;

import LLD_01_TicTacToe.Model.Board;
import LLD_01_TicTacToe.Model.Piece;
import LLD_01_TicTacToe.Model.Player;

import java.util.Scanner;

public class Main_01 {
    public static void main(String[] args) {
        System.out.println("Main class loaded");
        Scanner sc = new Scanner(System.in);

        System.out.println("Loading TicTacToe\n Enter board size: ");
        int n = sc.nextInt();

        Board board = new Board(n);

        Piece O = new Piece('O');
        Piece X = new Piece('X');

        Player Jetha = new Player("Jetha");
        Player Babita = new Player("Babita");

        System.out.println("Enter row column in 1 based indexing starting from top left (1,1)");
        String winner = "";
        board.printBoard();
        for(int serve=1; serve<=n*n; ++serve){
            int r = sc.nextInt();
            int c = sc.nextInt();

            if(r<1 || r>n || c<1 || c>n || board.getPosVal(r,c)!='.') {
                // invalid
                if(serve%2==0)winner="Jetha";
                else winner="Babita";
            }
            else{
                board.setPosVal(r,c,serve%2==0? 'O' : 'X');
            }

            board.printBoard();

            // check if current won
            if(board.isWon())winner = serve%2==0? "Babita" : "Jetha";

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
*
* */

/*
* Pending Works
* diagonal check left
* board size 1 case handle left
* can put all logic in while loop and give option to restart
* can give option to select player, whats the use of player class here?
* */