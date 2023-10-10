package TheGame.GUI;

import javax.swing.*;

import TheGame.GameLoop.GameLoop;
import TheGame.GameLoop.State;

public class PawnMovement {
    public boolean isValidMoveBlack(int[][] board, int startX, int startY, int endX, int endY) {
        // Check if the move is within the board bounds
        if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8) {
            return false;
        }

        int deltaY = endY - startY;
        int deltaX = endX - startX;

        if (deltaX == -1 && deltaY == 1 && (State.totalBoard[endY][endX] == 0 || State.totalBoard[endY][endX] == 1)) {
            // Diagonal down left, and destination is empty
            return true;
        } else if (deltaX == 0 && deltaY == 1 && (State.totalBoard[endY][endX] == 0
                || State.totalBoard[endY][endX] == 1)) {
            // Down (Black), and destination is empty
            return true;
        } else if (deltaX == 1 && deltaY == 1 && (State.totalBoard[endY][endX] == 0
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

        int deltaY = endY - startY;
        int deltaX = endX - startX;

        if (deltaX == -1 && deltaY == -1 && (State.totalBoard[endY][endX] == 0 || State.totalBoard[endY][endX] == -1)) {
            // Diagonal up left, and destination is empty
            return true;
        } else if (deltaX == 0 && deltaY == -1 && (State.totalBoard[endY][endX] == 0
                || State.totalBoard[endY][endX] == -1)) {
            // Up, and destination is empty
            return true;
        } else if (deltaX == 1 && deltaY == -1 && (State.totalBoard[endY][endX] == 0
                || State.totalBoard[endY][endX] == -1)) {
            // Diagonal up right, and destination is empty
            return true;
        }

        return false;
    }

}