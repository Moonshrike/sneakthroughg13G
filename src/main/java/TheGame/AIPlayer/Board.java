package TheGame.AIPlayer;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import TheGame.GUI.PawnMovement;

public class Board {
    int[][] boardValues;
    int totalMoves;

    public static final int DEFAULT_BOARD_SIZE = 8;

    public static final int IN_PROGRESS = 0;
    public static final int P1 = 1;
    public static final int P2 = 2;

    public Board() {
        boardValues = new int[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];

         boardValues[0][0] = P1;
         boardValues[7][7] = P2;

    }

    public Board(int boardSize) {
        boardValues = new int[boardSize][boardSize];
    }

    public Board(int[][] boardValues) {
        this.boardValues = boardValues;
        //this.totalMoves = 0;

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


    public void performMove(int player, Position p) {
        int startX = p.getX();
        int startY = p.getY();
    
        int endX=startX;
        int endY=startY;
    
    
        if (player == P1) {
            // P1's valid moves
            if (endX == startX - 1 && endY == startY) {
                // Valid forward move for P1
                // Check if the destination position is empty
            } else if (endX == startX - 1 && endY == startY - 1) {
                // Valid diagonal move up left for P1
                // Check if the destination position allows the move
            } else if (endX == startX - 1 && endY == startY + 1) {
                // Valid diagonal move up right for P1
                // Check if the destination position allows the move
            } else {
                // Handle invalid move for P1
            }
        } else if (player == P2) {
            // P2's valid moves
            if (endX == startX + 1 && endY == startY) {
                // Valid forward move for P2
                // Check if the destination position is empty
            } else if (endX == startX + 1 && endY == startY - 1) {
                // Valid diagonal move up left for P2
                // Check if the destination position allows the move
            } else if (endX == startX + 1 && endY == startY + 1) {
                // Valid diagonal move up right for P2
                // Check if the destination position allows the move
            } else {
                // Handle invalid move for P2
            }
        }
    
        // Check if the destination position is within the board's bounds
        if (isValidPosition(endX, endY)) {
            // Check if the destination position is empty
            if (boardValues[endX][endY] == 0) {
                // Perform the move
                boardValues[startX][startY] = 0; // Clear the starting position
                boardValues[endX][endY] = player;  // Update the destination position
                this.totalMoves++;
            }
        }
    }


    
    // Helper function to check if a position is within the board's bounds
    private boolean isValidPosition(int x, int y) {
        return x >= 0 && x < boardValues.length && y >= 0 && y < boardValues[0].length;
    }
    


    public int[][] getBoardValues() {
        return boardValues;
    }

    public void setBoardValues(int[][] boardValues) {
        this.boardValues = boardValues;
    }


        public int checkStatus() {
            // Check if Player 1 or Player 2 has reached their respective winning rows
            int NumRows = boardValues.length;
            int NumCol = boardValues[0].length;

            for (int col = 0; col < NumCol; col++) {
                if (boardValues[0][col] == P2) {
                    return P2;  // Player 2 wins if they reach the first row
                }
            }
            
            for (int col = 0; col < NumCol; col++) {
                if (boardValues[NumRows - 1][col] == P1) {
                    return P1;  // Player 2 wins if they reach the first row
               
                }
            }

                return IN_PROGRESS;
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
        case IN_PROGRESS:
            System.out.println("Game In Progress");
            break;
        }
    }
}