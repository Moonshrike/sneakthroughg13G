package sneakthrough.Pieces;

import sneakthrough.SNBoard.Square;

public class Pawn {
    final private int value = 1;
    final private String name = "p";
    private String id;
    public Square position;

    public Pawn(String id){
        this.id = id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void move(Square position){
        this.position = position;
    }

    public Square locate(){
        return this.position;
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
