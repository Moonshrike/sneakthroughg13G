package TheGame.AIPlayer;

<<<<<<< Updated upstream
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
This class encapsulates the state of the game at a particular moment 
 */

public class State {
    private Board board;
    private int playerNo;
    private int visitCount;
    private double winScore;

    public State() {
        board = new Board();
    }

    public State(State state) {
        this.board = new Board(state.getBoard());
        this.playerNo = state.getPlayerNo();
        this.visitCount = state.getVisitCount();
        this.winScore = state.getWinScore();
    }

    public State(Board board) {
        this.board = new Board(board);
    }

    Board getBoard() {
        return board;
    }

    void setBoard(Board board) {
        this.board = board;
    }

    int getPlayerNo() {
        return playerNo;
    }

    void setPlayerNo(int playerNo) {
        this.playerNo = playerNo;
    }

    int getOpponent() {
        return 3 - playerNo;
    }

    public int getVisitCount() {
        return visitCount;
    }

    public void setVisitCount(int visitCount) {
        this.visitCount = visitCount;
    }

    double getWinScore() {
        return winScore;
    }

    void setWinScore(double winScore) {
        this.winScore = winScore;
    }



    public static List<int[][]> getPossibleMovesColor(int[][] board, Boolean playerone) {
        List<int[][]> possibleStates = new ArrayList<>();
        int forwardStep = playerone ? -1 : 1;
        int turn = playerone ? 1 : -1;
        int enemy = playerone ? -1 : 1;
    
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (board[i][j] == turn) {
                    // Check forward move
                    int newI = i + forwardStep;
                    if (newI >= 0 && newI < 8 && board[newI][j] == 0) {
                        possibleStates.add(createNewState(board, i, j, newI, j));
                    }
                    // Check diagonal captures
                    for (int dy : new int[]{-1, 1}) {
                        int newJ = j + dy;
                        if (newI >= 0 && newI < 8 && newJ >= 0 && newJ < 8 && board[newI][newJ] == enemy) {
                            possibleStates.add(createNewState(board, i, j, newI, newJ));
                        }
                    }
                }
            }
        }
        return possibleStates;
    }

    private static int[][] createNewState(int[][] board, int fromRow, int fromCol, int toRow, int toCol) {
        int[][] newBoard = new int[8][8];
        for (int i = 0; i < board.length; i++) {
            System.arraycopy(board[i], 0, newBoard[i], 0, board[i].length);
        }
    
        newBoard[toRow][toCol] = newBoard[fromRow][fromCol];
        newBoard[fromRow][fromCol] = 0;
    
        return newBoard;
    }


    void incrementVisit() {
        this.visitCount++;
    }

    void addScore(double score) {
        if (this.winScore != Integer.MIN_VALUE)
            this.winScore += score;
    }

    // void randomPlay() {
    //     List<Position> availablePositions = this.board.getEmptyPositions();
    //     int totalPossibilities = availablePositions.size();
    //     int selectRandom = (int) (Math.random() * totalPossibilities);
    //     this.board.performMove(this.playerNo, availablePositions.get(selectRandom));
    // }

    void randomPlay() {
        List<Position> availablePositions = this.board.getEmptyPositions();
        if (!availablePositions.isEmpty()) {
            int totalPossibilities = availablePositions.size();
            int selectRandom = (int) (Math.random() * totalPossibilities);
            this.board.performMove(this.playerNo, availablePositions.get(selectRandom));
        } else {
            System.out.println("No available positions to make a move!");
            // Handle this scenario as needed in your game logic
        }
    }
    


    void togglePlayer() {
        this.playerNo = 3 - this.playerNo;
    }


    
}
=======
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
    public State(){

    }
}
>>>>>>> Stashed changes
