package TheGame.GameLoop;

/**
 * The State class has been made to track the state of the board.
 * 3 boards have been made to parse the information to the computer effectively in latter phases:
 * totalBoard tracks the state of all pawns on the board
 * p1Board and p2Board are tracking the perspectives of both players
 * Manipulation of those is done via GUI class for simplicity of accessing other boards.
 */
public class State {
    public static int[][] totalBoard = {
            { -1, -1, -1, -1, -1, -1, -1, -1 },
            { -1, -1, -1, -1, -1, -1, -1, -1 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 1, 1, 1, 1, 1, 1, 1, 1 },
            { 1, 1, 1, 1, 1, 1, 1, 1 }
    };
    public static int[][] p1Board = {
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 1, 1, 1, 1, 1, 1, 1, 1 },
            { 1, 1, 1, 1, 1, 1, 1, 1 }
    };
    public static int[][] p2Board = {
            { -1, -1, -1, -1, -1, -1, -1, -1 },
            { -1, -1, -1, -1, -1, -1, -1, -1 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 },
            { 0, 0, 0, 0, 0, 0, 0, 0 }
    };

    public State() {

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
