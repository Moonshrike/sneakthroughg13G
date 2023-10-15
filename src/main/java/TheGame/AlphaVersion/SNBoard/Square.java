package TheGame.AlphaVersion.SNBoard;

import TheGame.AlphaVersion.Pieces.Pawn;
import TheGame.AlphaVersion.Player.Player;

public class Square {
    final private String squareName;
    private Pawn piece = null;
    private boolean isOccupied;

    public Square(String name){
        this.squareName = name;
    }

    public void setPiece(Pawn piece) {
        this.piece = piece;
    }


    public void removePiece(){
        this.piece = null;
    }

    public Pawn getPiece() {
        return piece;
    }

    public String getSquareName(){
        return this.squareName;
    }
    public String showPiece(Player player){
        if (this.piece == null || !this.getPiece().belongsTo(player)){
            return " * ";
        }
        return " " + piece.getName() + " ";
    }
}
