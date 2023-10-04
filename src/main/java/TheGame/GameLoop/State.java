package TheGame.GameLoop;

public class State {
    private int[][] totalBoard = {
            {-1,-1,-1,-1,-1,-1,-1,-1},
            {-1,-1,-1,-1,-1,-1,-1,-1},
            {0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0},
            {1,1,1,1,1,1,1,1},
            {1,1,1,1,1,1,1,1}
    };
    private int[][] p1Board = {
            {0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0},
            {1,1,1,1,1,1,1,1},
            {1,1,1,1,1,1,1,1}
    };
    private int[][] p2Board = {
            {-1,-1,-1,-1,-1,-1,-1,-1},
            {-1,-1,-1,-1,-1,-1,-1,-1},
            {0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0},
            {0,0,0,0,0,0,0,0}
    };

    public State(){

    }

    public boolean isStateChanged(){
        return false;
    }

    public int[][] getP1Board() {
        return p1Board;
    }

    public int[][] getP2Board() {
        return p2Board;
    }

    public int[][] getTotalBoard() {
        return totalBoard;
    }

    public void setP1Board(int[][] p1Board) {
        this.p1Board = p1Board;
    }

    public void setP2Board(int[][] p2Board) {
        this.p2Board = p2Board;
    }

    public void setTotalBoard(int[][] totalBoard) {
        this.totalBoard = totalBoard;
    }
}
