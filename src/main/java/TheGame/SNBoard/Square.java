package sneakthrough.SNBoard;

import sneakthrough.Pieces.Pawn;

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
    public String showPiece(){
        if (this.piece == null){
            return " * ";
        }
        return " " + piece.getName() + " ";
    }
}
