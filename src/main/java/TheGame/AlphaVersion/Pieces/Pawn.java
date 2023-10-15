package TheGame.AlphaVersion.Pieces;

import TheGame.AlphaVersion.Player.Player;
import TheGame.AlphaVersion.SNBoard.Square;

public class Pawn {
    final private int value = 1;
    final private String name = "p";
    private String id;
    public Square position;
    private Player belongsToPlayer;

    public Pawn(String id){
        this.id = id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean belongsTo(Player player){
        if (player.getPiece(this.getId()) != null){
            return true;
        }
        return false;
    }
    


    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
