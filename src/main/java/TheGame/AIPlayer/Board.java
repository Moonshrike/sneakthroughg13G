package TheGame.AIPlayer;



import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Board {
    int[][] boardValues;
    int totalMoves;

    public static final int DEFAULT_BOARD_SIZE = 4;

    public static final int IN_PROGRESS = -1;
    public static final int DRAW = 0;
    public static final int P1 = 1;
    public static final int P2 = 2;

    public Board() {
        boardValues = new int[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        initializeCustomBoard();

    }

    public Board(int boardSize) {
        boardValues = new int[boardSize][boardSize];
    }

    public Board(int[][] boardValues) {
        this.boardValues = boardValues;
    }

    public Board(int[][] boardValues, int totalMoves) {
        this.boardValues = boardValues;
        this.totalMoves = totalMoves;
    }

    public Board(Board board) {
        int boardLength = board.getBoardValues().length;
        this.boardValues = new int[boardLength][boardLength];
        int[][] boardValues = board.getBoardValues();
        int n = boardValues.length;
        for (int i = 0; i < n; i++) {
            int m = boardValues[i].length;
            for (int j = 0; j < m; j++) {
                this.boardValues[i][j] = boardValues[i][j];
            }
        }
    }


    public void initializeCustomBoard() {
        boardValues[0][0] = P1;
        boardValues[3][3] = P2;
    }


    // public void performMove(int player, Position p) {
    //     this.totalMoves++;
    //     boardValues[p.getX()][p.getY()] = player;
    // }

    public int[][] getBoardValues() {
        return boardValues;
    }

    public void setBoardValues(int[][] boardValues) {
        this.boardValues = boardValues;
    }



    public void performMove(int player, Position p) {
        this.totalMoves++;
        int[] playerPosition = findPlayerPosition(player);
    
        int x = playerPosition[0];
        int y = playerPosition[1];
    
        int newX = p.getX();
        int newY = p.getY();
    
        if (isValidMove(x, y, newX, newY)) {
            boardValues[x][y] = 0;
            boardValues[newX][newY] = player;
        }
    }

    private boolean isValidMove(int currentX, int currentY, int newX, int newY) {
        int boardSize = boardValues.length;
    
        // Check if the new position is within the board boundaries
        if (newX >= 0 && newX < boardSize && newY >= 0 && newY < boardSize) {
            // Check if the new position is adjacent to the current position
            int deltaX = Math.abs(newX - currentX);
            int deltaY = Math.abs(newY - currentY);
            return (deltaX == 1 && deltaY == 0) || (deltaX == 0 && deltaY == 1);
        }
    
        return false;
    }
    // public void performMove(int player, int direction) {
    //     this.totalMoves++;
    //     int[] playerPosition = findPlayerPosition(player);

    //     int x = playerPosition[0];
    //     int y = playerPosition[1];

    //     switch (direction) {
    //         case 0: // Up
    //             if (x > 0) {
    //                 boardValues[x][y] = 0;
    //                 x--;
    //                 boardValues[x][y] = player;
    //             }
    //             break;
    //         case 1: // Left
    //             if (y > 0) {
    //                 boardValues[x][y] = 0;
    //                 y--;
    //                 boardValues[x][y] = player;
    //             }
    //             break;
    //         case 2: // Right
    //             if (y < boardValues[0].length - 1) {
    //                 boardValues[x][y] = 0;
    //                 y++;
    //                 boardValues[x][y] = player;
    //             }
    //             break;
    //     }
    // }

    // public int checkStatus() {
    //     int boardSize = boardValues.length;
    //     int maxIndex = boardSize - 1;
    //     int[] diag1 = new int[boardSize];
    //     int[] diag2 = new int[boardSize];
        
    //     for (int i = 0; i < boardSize; i++) {
    //         int[] row = boardValues[i];
    //         int[] col = new int[boardSize];
    //         for (int j = 0; j < boardSize; j++) {
    //             col[j] = boardValues[j][i];
    //         }
            
    //         int checkRowForWin = checkForWin(row);
    //         if(checkRowForWin!=0)
    //             return checkRowForWin;
            
    //         int checkColForWin = checkForWin(col);
    //         if(checkColForWin!=0)
    //             return checkColForWin;
            
    //         diag1[i] = boardValues[i][i];
    //         diag2[i] = boardValues[maxIndex - i][i];
    //     }

    //     int checkDia1gForWin = checkForWin(diag1);
    //     if(checkDia1gForWin!=0)
    //         return checkDia1gForWin;
        
    //     int checkDiag2ForWin = checkForWin(diag2);
    //     if(checkDiag2ForWin!=0)
    //         return checkDiag2ForWin;
        
    //     if (getEmptyPositions().size() > 0)
    //         return IN_PROGRESS;
    //     else
    //         return DRAW;
    // }


    private int[] findPlayerPosition(int player) {
        int[] position = new int[2];
        for (int i = 0; i < boardValues.length; i++) {
            for (int j = 0; j < boardValues[0].length; j++) {
                if (boardValues[i][j] == player) {
                    position[0] = i;
                    position[1] = j;
                    return position;
                }
            }
        }
        return position;
    }

    public int checkStatus() {
        int[] p1Position = findPlayerPosition(P1);
        int[] p2Position = findPlayerPosition(P2);

        if (p1Position[0] == 0) {
            return P1; // Player 1 reached the first row and wins
        } else if (p2Position[0] == boardValues.length - 1) {
            return P2; // Player 2 reached the last row and wins
        } else if (totalMoves >= DEFAULT_BOARD_SIZE * DEFAULT_BOARD_SIZE) {
            return IN_PROGRESS; // The game is a draw
        } else {
            return IN_PROGRESS; // The game is still in progress
        }
    }


    private int checkForWin(int[] row) {
        boolean isEqual = true;
        int size = row.length;
        int previous = row[0];
        for (int i = 0; i < size; i++) {
            if (previous != row[i]) {
                isEqual = false;
                break;
            }
            previous = row[i];
        }
        if(isEqual)
            return previous;
        else
            return 0;
    }

    public void printBoard() {
        int size = this.boardValues.length;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(boardValues[i][j] + " ");
            }
            System.out.println();
        }
    }

    public List<Position> getEmptyPositions() {
        int size = this.boardValues.length;
        List<Position> emptyPositions = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (boardValues[i][j] == 0)
                    emptyPositions.add(new Position(i, j));
            }
        }
        return emptyPositions;
    }

    public void printStatus() {
        switch (this.checkStatus()) {
        case P1:
            System.out.println("Player 1 wins");
            break;
        case P2:
            System.out.println("Player 2 wins");
            break;
        case DRAW:
            System.out.println("Game Draw");
            break;
        case IN_PROGRESS:
            System.out.println("Game In Progress");
            break;
        }
    }
}
