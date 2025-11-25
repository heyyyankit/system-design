package LLD_01_TicTacToe.Model;

public class Player {
    String name;
    PieceType pieceType;
    public Player(String s, PieceType p){
        name = s;
        pieceType = p;
    }

    public String getName() {
        return name;
    }

    public PieceType getPiece() {
        return pieceType;
    }
}
