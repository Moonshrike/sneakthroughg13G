package TheGame.GUI;

import TheGame.GameLoop.State;

public class PawnMovement {
    String winner = "white";
    public boolean isValidMoveBlack(int[][] board, int startX, int startY, int endX, int endY) {
        // Check if the move is within the board bounds
        if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8) {
            return false;
        }

        int verticalDistance = endY - startY;
        int horizontalDistance = endX - startX;

        if (horizontalDistance == -1 && verticalDistance == 1 && (State.totalBoard[endY][endX] == 0 || State.totalBoard[endY][endX] == 1)) {
            // Diagonal down left, and destination is empty
            return true;
        } else if (horizontalDistance == 0 && verticalDistance == 1 && (State.totalBoard[endY][endX] == 0
                || State.totalBoard[endY][endX] == 1)) {
            // Down (Black), and destination is empty
            return true;
        } else if (horizontalDistance == 1 && verticalDistance == 1 && (State.totalBoard[endY][endX] == 0
                || State.totalBoard[endY][endX] == 1)) {
            // Diagonal down right, and destination is empty
            return true;
        }

        return false;
    }

    public boolean isValidMoveWhite(int[][] board, int startX, int startY, int endX, int endY) {
        // Check if the move is within the board bounds
        if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8) {
            return false;
        }

        int verticalDistance = endY - startY;
        int horizontalDistance = endX - startX;

        if (horizontalDistance == -1 && verticalDistance == -1 && (State.totalBoard[endY][endX] == 0 || State.totalBoard[endY][endX] == -1)) {
            // Diagonal up left, and destination is empty
            return true;
        } else if (horizontalDistance == 0 && verticalDistance == -1 && (State.totalBoard[endY][endX] == 0
                || State.totalBoard[endY][endX] == -1)) {
            // Up, and destination is empty
            return true;
        } else if (horizontalDistance == 1 && verticalDistance == -1 && (State.totalBoard[endY][endX] == 0
                || State.totalBoard[endY][endX] == -1)) {
            // Diagonal up right, and destination is empty
            return true;
        }

        return false;
    }

    public int GameTerminate(int[][] board) {
        int numRows = board.length;
        int numCols = board[0].length;

        // Check if any white pawn reached row 0
        for (int col = 0; col < numCols; col++) {
            if (board[0][col] == 1) {
                return 1;
                
            }
        }

        // Check if any black pawn reached row 7
        for (int col = 0; col < numCols; col++) {
            if (board[numRows - 1][col] == -1) {

                return 2;
            }
        }

        return 0;
    }
}