package TheGame.AlphaVersion.Player;

import TheGame.AlphaVersion.Pieces.Pawn;
import TheGame.AlphaVersion.SNBoard.Square;

import java.util.Hashtable;

public class Player {
    final private String playerID;
    private Pawn piecePool[] = new Pawn[16];
    Hashtable<String, Pawn> pieceID = new Hashtable<>();

    public Player(String playerID){
        this.playerID = playerID;
        for (int i = 0; i < piecePool.length; i++) {
            piecePool[i] = new Pawn(null);
        }
    }

    public Pawn[] getPiecePool() {
        return piecePool;
    }

    public Pawn getPiece(String id) {
        return this.pieceID.get(id);
    }

    public void assignPawnID(String id, Pawn pawn){
        pawn.setId(id);
        pieceID.put(id, pawn);
    }

    public void movePiece(String pawnID, Square to){

    }

}
